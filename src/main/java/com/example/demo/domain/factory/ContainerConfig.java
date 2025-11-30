package com.example.demo.domain.factory;

import java.util.List;
import java.util.Map;


public class ContainerConfig {
    private List<String> additionalPorts;
    private List<String> additionalVolumes;
    private Map<String, String> additionalEnvironmentVariables;
    private Integer capacityMB;

    public ContainerConfig() {
    }

    public ContainerConfig(List<String> additionalPorts, List<String> additionalVolumes,
                          Map<String, String> additionalEnvironmentVariables, Integer capacityMB) {
        this.additionalPorts = additionalPorts;
        this.additionalVolumes = additionalVolumes;
        this.additionalEnvironmentVariables = additionalEnvironmentVariables;
        this.capacityMB = capacityMB;
    }

    public List<String> getAdditionalPorts() {
        return additionalPorts;
    }

    public void setAdditionalPorts(List<String> additionalPorts) {
        this.additionalPorts = additionalPorts;
    }

    public List<String> getAdditionalVolumes() {
        return additionalVolumes;
    }

    public void setAdditionalVolumes(List<String> additionalVolumes) {
        this.additionalVolumes = additionalVolumes;
    }

    public Map<String, String> getAdditionalEnvironmentVariables() {
        return additionalEnvironmentVariables;
    }

    public void setAdditionalEnvironmentVariables(Map<String, String> additionalEnvironmentVariables) {
        this.additionalEnvironmentVariables = additionalEnvironmentVariables;
    }

    public Integer getCapacityMB() {
        return capacityMB;
    }

    public void setCapacityMB(Integer capacityMB) {
        this.capacityMB = capacityMB;
    }
}
