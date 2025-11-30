package com.example.demo.domain.factory;

import com.example.demo.domain.model.Container;

public interface ContainerFactory {

    public Container create(String name);

    public Container createWithConfig(String name, ContainerConfig customConfig);

    public String getContainerType();
}
