package com.example.demo.domain.factory;

import com.example.demo.domain.model.Container;
import com.example.demo.domain.model.ContainerStatus;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Factory para crear contenedores N8n pre-configurados
 * N8n es una herramienta de automatización de flujos de trabajo
 */
@Component
public class N8nContainerFactory implements ContainerFactory {

    private static final String DEFAULT_IMAGE = "n8nio/n8n:latest";
    private static final String DEFAULT_PORT = "5678:5678";
    private static final String DEFAULT_DATA_VOLUME = "/home/node/.n8n";
    private static final String DEFAULT_FILES_VOLUME = "/files";
    private static final Integer DEFAULT_CAPACITY_MB = 512;

    @Override
    public Container create(String name) {
        return Container.builder()
                .name(name)
                .image(DEFAULT_IMAGE)
                .ports(getDefaultPorts())
                .volumes(new ArrayList<>())  // Sin volúmenes por defecto para evitar errores de montaje
                .environmentVariables(getDefaultEnvironmentVariables())
                .capacityMB(DEFAULT_CAPACITY_MB)
                .status(ContainerStatus.CREATED)
                .build();
    }

    @Override
    public Container createWithConfig(String name, ContainerConfig customConfig) {
        List<String> ports = new ArrayList<>(getDefaultPorts());
        List<String> volumes = new ArrayList<>();  // Sin volúmenes por defecto
        Map<String, String> envVars = new HashMap<>(getDefaultEnvironmentVariables());

        // Agregar configuraciones personalizadas
        if (customConfig.getAdditionalPorts() != null) {
            ports.addAll(customConfig.getAdditionalPorts());
        }

        if (customConfig.getAdditionalVolumes() != null) {
            volumes.addAll(customConfig.getAdditionalVolumes());
        }

        if (customConfig.getAdditionalEnvironmentVariables() != null) {
            envVars.putAll(customConfig.getAdditionalEnvironmentVariables());
        }

        Integer capacity = customConfig.getCapacityMB() != null
                ? customConfig.getCapacityMB()
                : DEFAULT_CAPACITY_MB;

        return Container.builder()
                .name(name)
                .image(DEFAULT_IMAGE)
                .ports(ports)
                .volumes(volumes)
                .environmentVariables(envVars)
                .capacityMB(capacity)
                .status(ContainerStatus.CREATED)
                .build();
    }

    @Override
    public String getContainerType() {
        return "n8n";
    }

    private List<String> getDefaultPorts() {
        List<String> ports = new ArrayList<>();
        ports.add(DEFAULT_PORT);
        return ports;
    }

    private List<String> getDefaultVolumes() {
        List<String> volumes = new ArrayList<>();
        volumes.add(DEFAULT_DATA_VOLUME);
        volumes.add(DEFAULT_FILES_VOLUME);
        return volumes;
    }

    private Map<String, String> getDefaultEnvironmentVariables() {
        Map<String, String> envVars = new HashMap<>();
        envVars.put("N8N_BASIC_AUTH_ACTIVE", "true");
        envVars.put("N8N_BASIC_AUTH_USER", "admin");
        envVars.put("N8N_BASIC_AUTH_PASSWORD", "admin123");
        envVars.put("N8N_PORT", "5678");
        envVars.put("WEBHOOK_URL", "http://localhost:5678/");
        envVars.put("GENERIC_TIMEZONE", "America/New_York");
        return envVars;
    }
}
