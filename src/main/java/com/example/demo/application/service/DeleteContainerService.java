package com.example.demo.application.service;

import com.example.demo.application.port.in.DeleteContainerUseCase;
import com.example.demo.application.port.out.ContainerRepository;
import org.springframework.stereotype.Service;

@Service
public class DeleteContainerService implements DeleteContainerUseCase {

    private final ContainerRepository containerRepository;

    public DeleteContainerService(ContainerRepository containerRepository) {
        this.containerRepository = containerRepository;
    }

    @Override
    public boolean execute(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Container ID cannot be null or empty");
        }

        // Verificar que existe el contenedor antes de eliminarlo
        if (!containerRepository.findById(id).isPresent()) {
            throw new IllegalArgumentException("Container with ID '" + id + "' not found");
        }

        return containerRepository.deleteById(id);
    }
}
