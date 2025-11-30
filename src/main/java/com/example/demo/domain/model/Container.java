package com.example.demo.domain.model;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Getter
public class Container {
    private String id;
    private String name;
    private String image;
    private List<String> ports;
    private List<String> volumes;
    private Map<String, String> environmentVariables;
    private ContainerStatus status;
    private Integer capacityMB; // Capacidad opcional en MB
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Container(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.image = builder.image;
        this.ports = builder.ports;
        this.volumes = builder.volumes;
        this.environmentVariables = builder.environmentVariables;
        this.status = builder.status;
        this.capacityMB = builder.capacityMB;
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    // Métodos de negocio
    public void updateStatus(ContainerStatus newStatus) {
        this.status = newStatus;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean isRunning() {
        return this.status == ContainerStatus.RUNNING;
    }

    public boolean hasCapacityLimit() {
        return this.capacityMB != null;
    }

    // Builder Pattern
    public static class Builder {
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

        private Builder() {
            this.status = ContainerStatus.CREATED;
            this.createdAt = LocalDateTime.now();
            this.updatedAt = LocalDateTime.now();
        }

        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder image(String image) {
            this.image = image;
            return this;
        }

        public Builder ports(List<String> ports) {
            this.ports = ports;
            return this;
        }

        public Builder volumes(List<String> volumes) {
            this.volumes = volumes;
            return this;
        }

        public Builder environmentVariables(Map<String, String> environmentVariables) {
            this.environmentVariables = environmentVariables;
            return this;
        }

        public Builder status(ContainerStatus status) {
            this.status = status;
            return this;
        }

        public Builder capacityMB(Integer capacityMB) {
            this.capacityMB = capacityMB;
            return this;
        }

        public Builder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public Container build() {
            validateRequiredFields();
            return new Container(this);
        }

        private void validateRequiredFields() {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Container name is required");
            }
            if (image == null || image.trim().isEmpty()) {
                throw new IllegalArgumentException("Container image is required");
            }
        }
    }
}
