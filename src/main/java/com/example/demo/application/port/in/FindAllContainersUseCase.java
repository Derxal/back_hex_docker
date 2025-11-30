package com.example.demo.application.port.in;

import com.example.demo.domain.model.Container;

import java.util.List;

public interface FindAllContainersUseCase {
    List<Container> execute();
}
