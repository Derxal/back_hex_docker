package com.example.demo.application.port.out;

import com.example.demo.domain.model.Container;

import java.util.List;
import java.util.Optional;

public interface ContainerRepository {

    public Container save(Container container);

    public Optional<Container> findById(String id);

    public Optional<Container> findByName(String name);

    public List<Container> findAll();

    public boolean deleteById(String id);

    public boolean existsByName(String name);

    public List<Container> findAllActive();

    public Container start(String id);

    public Container stop(String id);
}
