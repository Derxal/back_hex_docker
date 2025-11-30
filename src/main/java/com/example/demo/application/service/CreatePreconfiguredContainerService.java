package com.example.demo.application.service;

import com.example.demo.application.port.in.CreatePreconfiguredContainerCommand;
import com.example.demo.application.port.in.CreatePreconfiguredContainerUseCase;
import com.example.demo.application.port.out.ContainerRepository;
import com.example.demo.domain.factory.ContainerFactory;
import com.example.demo.domain.model.Container;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class CreatePreconfiguredContainerService implements CreatePreconfiguredContainerUseCase {

    private final ContainerRepository containerRepository;
    private final Map<String, ContainerFactory> factoryMap;

    public CreatePreconfiguredContainerService(ContainerRepository containerRepository,
                                               List<ContainerFactory> factories) {
        this.containerRepository = containerRepository;
        // Crear un mapa de factories por tipo de contenedor
        this.factoryMap = factories.stream()
                .collect(Collectors.toMap(
                        ContainerFactory::getContainerType,
                        Function.identity()
                ));
    }

    @Override
    public Container execute(CreatePreconfiguredContainerCommand command) {
        // Validar que no exista un contenedor con el mismo nombre
        if (containerRepository.existsByName(command.getName())) {
            throw new IllegalArgumentException(
                    "Container with name '" + command.getName() + "' already exists"
            );
        }

        // Obtener la factory apropiada según el tipo de contenedor
        ContainerFactory factory = factoryMap.get(command.getContainerType().toLowerCase());

        if (factory == null) {
            throw new IllegalArgumentException(
                    "Unknown container type: " + command.getContainerType() +
                    ". Available types: " + String.join(", ", factoryMap.keySet())
            );
        }

        // Crear el contenedor usando la factory
        Container container;
        if (command.getCustomConfig() != null) {
            container = factory.createWithConfig(command.getName(), command.getCustomConfig());
        } else {
            container = factory.create(command.getName());
        }

        // Guardar el contenedor
        return containerRepository.save(container);
    }


    public List<String> getAvailableContainerTypes() {
        return factoryMap.keySet().stream().sorted().collect(Collectors.toList());
    }
}
