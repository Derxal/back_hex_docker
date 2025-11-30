package com.example.demo.application.port.in;

import java.util.List;
import java.util.Map;

public class CreateContainerCommand {
    private final String name;
    private final String image;
    private final List<String> ports;
    private final List<String> volumes;
    private final Map<String, String> environmentVariables;
    private final Integer capacityMB;

    public CreateContainerCommand(String name, String image, List<String> ports,
                                  List<String> volumes, Map<String, String> environmentVariables,
                                  Integer capacityMB) {
        this.name = name;
        this.image = image;
        this.ports = ports;
        this.volumes = volumes;
        this.environmentVariables = environmentVariables;
        this.capacityMB = capacityMB;
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }

    public List<String> getPorts() {
        return ports;
    }

    public List<String> getVolumes() {
        return volumes;
    }

    public Map<String, String> getEnvironmentVariables() {
        return environmentVariables;
    }

    public Integer getCapacityMB() {
        return capacityMB;
    }
}
