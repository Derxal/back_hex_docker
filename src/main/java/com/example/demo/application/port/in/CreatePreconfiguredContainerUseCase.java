package com.example.demo.application.port.in;

import com.example.demo.domain.model.Container;

public interface CreatePreconfiguredContainerUseCase {
    Container execute(CreatePreconfiguredContainerCommand command);
}
