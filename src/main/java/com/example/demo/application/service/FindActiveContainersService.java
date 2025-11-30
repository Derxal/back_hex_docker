package com.example.demo.application.service;

import com.example.demo.application.port.in.FindActiveContainersUseCase;
import com.example.demo.application.port.out.ContainerRepository;
import com.example.demo.domain.model.Container;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FindActiveContainersService implements FindActiveContainersUseCase {

    private final ContainerRepository containerRepository;

    public FindActiveContainersService(ContainerRepository containerRepository) {
        this.containerRepository = containerRepository;
    }

    @Override
    public List<Container> execute() {
        return containerRepository.findAllActive();
    }
}
