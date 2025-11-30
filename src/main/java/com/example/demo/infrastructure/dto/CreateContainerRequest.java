package com.example.demo.infrastructure.dto;

import java.util.List;
import java.util.Map;

public class CreateContainerRequest {
    private String name;
    private String image;
    private List<String> ports;
    private List<String> volumes;
    private Map<String, String> environmentVariables;
    private Integer capacityMB;

    public CreateContainerRequest() {
    }

    public CreateContainerRequest(String name, String image, List<String> ports,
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

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public List<String> getPorts() {
        return ports;
    }

    public void setPorts(List<String> ports) {
        this.ports = ports;
    }

    public List<String> getVolumes() {
        return volumes;
    }

    public void setVolumes(List<String> volumes) {
        this.volumes = volumes;
    }

    public Map<String, String> getEnvironmentVariables() {
        return environmentVariables;
    }

    public void setEnvironmentVariables(Map<String, String> environmentVariables) {
        this.environmentVariables = environmentVariables;
    }

    public Integer getCapacityMB() {
        return capacityMB;
    }

    public void setCapacityMB(Integer capacityMB) {
        this.capacityMB = capacityMB;
    }
}
