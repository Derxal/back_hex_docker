package com.example.demo.application.port.in;

import com.example.demo.domain.factory.ContainerConfig;

public class CreatePreconfiguredContainerCommand {
    private final String containerType;
    private final String name;
    private final ContainerConfig customConfig;

    public CreatePreconfiguredContainerCommand(String containerType, String name, ContainerConfig customConfig) {
        this.containerType = containerType;
        this.name = name;
        this.customConfig = customConfig;
    }

    public String getContainerType() {
        return containerType;
    }

    public String getName() {
        return name;
    }

    public ContainerConfig getCustomConfig() {
        return customConfig;
    }
}
