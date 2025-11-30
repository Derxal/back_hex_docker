package com.example.demo.application.service;

import com.example.demo.application.port.in.StartContainerUseCase;
import com.example.demo.application.port.out.ContainerRepository;
import com.example.demo.domain.model.Container;
import org.springframework.stereotype.Service;

@Service
public class StartContainerService implements StartContainerUseCase {

    private final ContainerRepository containerRepository;

    public StartContainerService(ContainerRepository containerRepository) {
        this.containerRepository = containerRepository;
    }

    @Override
    public Container execute(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Container ID cannot be null or empty");
        }
        return containerRepository.start(id);
    }
}
