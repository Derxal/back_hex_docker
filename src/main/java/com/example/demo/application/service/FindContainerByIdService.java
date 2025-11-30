package com.example.demo.application.service;

import com.example.demo.application.port.in.FindContainerByIdUseCase;
import com.example.demo.application.port.out.ContainerRepository;
import com.example.demo.domain.model.Container;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FindContainerByIdService implements FindContainerByIdUseCase {

    private final ContainerRepository containerRepository;

    public FindContainerByIdService(ContainerRepository containerRepository) {
        this.containerRepository = containerRepository;
    }

    @Override
    public Optional<Container> execute(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Container ID cannot be null or empty");
        }
        return containerRepository.findById(id);
    }
}
