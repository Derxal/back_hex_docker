package com.example.demo.application.port.in;

import com.example.demo.domain.model.Container;

import java.util.Optional;

public interface FindContainerByIdUseCase {
    Optional<Container> execute(String id);
}
