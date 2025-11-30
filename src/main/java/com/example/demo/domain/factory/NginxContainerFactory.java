package com.example.demo.domain.factory;

import com.example.demo.domain.model.Container;
import com.example.demo.domain.model.ContainerStatus;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Factory para crear contenedores Nginx pre-configurados
 */
@Component
public class NginxContainerFactory implements ContainerFactory {

    private static final String DEFAULT_IMAGE = "nginx";
    private static final String DEFAULT_HTTP_PORT = "80:80";
    private static final String DEFAULT_HTML_VOLUME = "/usr/share/nginx/html";
    private static final String DEFAULT_CONFIG_VOLUME = "/etc/nginx/nginx.conf";
    private static final Integer DEFAULT_CAPACITY_MB = 256;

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
        return "nginx";
    }

    private List<String> getDefaultPorts() {
        List<String> ports = new ArrayList<>();
        ports.add(DEFAULT_HTTP_PORT);
        return ports;
    }

    private List<String> getDefaultVolumes() {
        List<String> volumes = new ArrayList<>();
        volumes.add(DEFAULT_HTML_VOLUME);
        volumes.add(DEFAULT_CONFIG_VOLUME);
        return volumes;
    }

    private Map<String, String> getDefaultEnvironmentVariables() {
        Map<String, String> envVars = new HashMap<>();
        envVars.put("NGINX_HOST", "localhost");
        envVars.put("NGINX_PORT", "80");
        return envVars;
    }
}
