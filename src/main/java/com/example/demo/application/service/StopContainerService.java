package com.example.demo.application.service;

import com.example.demo.application.port.in.StopContainerUseCase;
import com.example.demo.application.port.out.ContainerRepository;
import com.example.demo.domain.model.Container;
import org.springframework.stereotype.Service;

@Service
public class StopContainerService implements StopContainerUseCase {

    private final ContainerRepository containerRepository;

    public StopContainerService(ContainerRepository containerRepository) {
        this.containerRepository = containerRepository;
    }

    @Override
    public Container execute(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Container ID cannot be null or empty");
        }
        return containerRepository.stop(id);
    }
}
