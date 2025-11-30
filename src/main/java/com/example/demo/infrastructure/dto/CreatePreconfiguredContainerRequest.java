package com.example.demo.infrastructure.dto;

import com.example.demo.domain.factory.ContainerConfig;

public class CreatePreconfiguredContainerRequest {
    private String name;
    private Integer port;
    private ContainerConfig customConfig;

    public CreatePreconfiguredContainerRequest() {
    }

    public CreatePreconfiguredContainerRequest(String name, Integer port, ContainerConfig customConfig) {
        this.name = name;
        this.port = port;
        this.customConfig = customConfig;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

    public ContainerConfig getCustomConfig() {
        return customConfig;
    }

    public void setCustomConfig(ContainerConfig customConfig) {
        this.customConfig = customConfig;
    }
}
