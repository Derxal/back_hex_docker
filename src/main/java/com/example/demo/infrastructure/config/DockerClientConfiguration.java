package com.example.demo.infrastructure.config;

import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.core.DefaultDockerClientConfig;
import com.github.dockerjava.core.DockerClientConfig;
import com.github.dockerjava.core.DockerClientImpl;
import com.github.dockerjava.httpclient5.ApacheDockerHttpClient;
import com.github.dockerjava.transport.DockerHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DockerClientConfiguration {

    private static final Logger logger = LoggerFactory.getLogger(DockerClientConfiguration.class);

    @Bean
    public DockerClient dockerClient() {
        String osName = System.getProperty("os.name").toLowerCase();

        // Lista de configuraciones a probar en orden
        List<String> dockerHosts = new ArrayList<>();

        // Primero, verificar si hay una variable de entorno DOCKER_HOST
        String envDockerHost = System.getenv("DOCKER_HOST");
        if (envDockerHost != null && !envDockerHost.isEmpty()) {
            logger.info("Variable DOCKER_HOST encontrada: {}", envDockerHost);
            dockerHosts.add(envDockerHost);
        }

        if (osName.contains("win")) {
            // Windows: probar múltiples configuraciones
            logger.info("Sistema operativo detectado: Windows");

            // Docker Desktop con WSL2 (contexto desktop-linux)
            dockerHosts.add("npipe:////./pipe/docker_engine");
            dockerHosts.add("npipe:////./pipe/docker_engine_linux");
            dockerHosts.add("npipe:////./pipe/dockerDesktopLinuxEngine");
            dockerHosts.add("npipe:////./pipe/dockerDesktopEngine");

            // TCP (si está habilitado)
            dockerHosts.add("tcp://localhost:2375");
            dockerHosts.add("tcp://127.0.0.1:2375");
        } else if (osName.contains("mac")) {
            logger.info("Sistema operativo detectado: macOS");
            dockerHosts.add("unix:///var/run/docker.sock");
        } else {
            logger.info("Sistema operativo detectado: Linux");
            dockerHosts.add("unix:///var/run/docker.sock");
        }

        // También intentar con configuración por defecto (sin especificar dockerHost)
        dockerHosts.add(null);

        // Intentar cada configuración hasta encontrar una que funcione
        for (String dockerHost : dockerHosts) {
            try {
                if (dockerHost == null) {
                    logger.info("Intentando conectar con Docker usando configuración por defecto");
                } else {
                    logger.info("Intentando conectar con Docker usando: {}", dockerHost);
                }

                DefaultDockerClientConfig.Builder configBuilder = DefaultDockerClientConfig.createDefaultConfigBuilder();

                if (dockerHost != null) {
                    configBuilder.withDockerHost(dockerHost);
                }

                DockerClientConfig config = configBuilder.build();

                DockerHttpClient httpClient = new ApacheDockerHttpClient.Builder()
                        .dockerHost(config.getDockerHost())
                        .sslConfig(config.getSSLConfig())
                        .maxConnections(100)
                        .connectionTimeout(Duration.ofSeconds(5))
                        .responseTimeout(Duration.ofSeconds(10))
                        .build();

                DockerClient client = DockerClientImpl.getInstance(config, httpClient);

                // Probar la conexión haciendo ping
                client.pingCmd().exec();

                logger.info("✅ Conexión exitosa con Docker usando: {}", dockerHost);
                return client;

            } catch (Exception e) {
                logger.warn("❌ No se pudo conectar usando {}", dockerHost);
                logger.warn("   Error: {}", e.getClass().getSimpleName());
                logger.warn("   Mensaje: {}", e.getMessage());
                if (e.getCause() != null) {
                    logger.warn("   Causa: {}", e.getCause().getMessage());
                }
            }
        }

        // Si ninguna configuración funcionó, lanzar error descriptivo
        List<String> testedConfigs = new ArrayList<>();
        for (String host : dockerHosts) {
            testedConfigs.add(host != null ? host : "configuración por defecto");
        }

        String errorMessage = String.format(
            "No se pudo conectar con Docker. Configuraciones probadas: %s. " +
            "Asegúrate de que Docker Desktop está corriendo y accesible.",
            String.join(", ", testedConfigs)
        );

        logger.error(errorMessage);
        throw new RuntimeException(errorMessage);
    }
}
