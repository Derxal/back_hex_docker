package com.example.demo.application.service;

import com.example.demo.application.port.in.CreateContainerCommand;
import com.example.demo.application.port.in.CreateContainerUseCase;
import com.example.demo.application.port.out.ContainerRepository;
import com.example.demo.domain.model.Container;
import com.example.demo.domain.model.ContainerStatus;
import org.springframework.stereotype.Service;

@Service
public class CreateContainerService implements CreateContainerUseCase {

    private final ContainerRepository containerRepository;

    public CreateContainerService(ContainerRepository containerRepository) {
        this.containerRepository = containerRepository;
    }

    @Override
    public Container execute(CreateContainerCommand command) {
        // Validar que no exista un contenedor con el mismo nombre
        if (containerRepository.existsByName(command.getName())) {
            throw new IllegalArgumentException("Container with name '" + command.getName() + "' already exists");
        }

        // Crear el contenedor usando el Builder pattern
        Container container = Container.builder()
                .name(command.getName())
                .image(command.getImage())
                .ports(command.getPorts())
                .volumes(command.getVolumes())
                .environmentVariables(command.getEnvironmentVariables())
                .capacityMB(command.getCapacityMB())
                .status(ContainerStatus.CREATED)
                .build();

        // Guardar el contenedor
        return containerRepository.save(container);
    }
}
