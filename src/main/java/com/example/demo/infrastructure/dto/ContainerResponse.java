package com.example.demo.infrastructure.dto;

import com.example.demo.domain.model.ContainerStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class ContainerResponse {
    private String id;
    private String name;
    private String image;
    private List<String> ports;
    private List<String> volumes;
    private Map<String, String> environmentVariables;
    private ContainerStatus status;
    private Integer capacityMB;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ContainerResponse() {
    }

    public ContainerResponse(String id, String name, String image, List<String> ports,
                             List<String> volumes, Map<String, String> environmentVariables,
                             ContainerStatus status, Integer capacityMB,
                             LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.ports = ports;
        this.volumes = volumes;
        this.environmentVariables = environmentVariables;
        this.status = status;
        this.capacityMB = capacityMB;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public ContainerStatus getStatus() {
        return status;
    }

    public void setStatus(ContainerStatus status) {
        this.status = status;
    }

    public Integer getCapacityMB() {
        return capacityMB;
    }

    public void setCapacityMB(Integer capacityMB) {
        this.capacityMB = capacityMB;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
