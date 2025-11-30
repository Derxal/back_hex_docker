package com.example.demo.infrastructure.mapper;

import com.example.demo.application.port.in.CreateContainerCommand;
import com.example.demo.domain.model.Container;
import com.example.demo.infrastructure.dto.CreateContainerRequest;
import com.example.demo.infrastructure.dto.ContainerResponse;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ContainerMapper {

    public CreateContainerCommand toCommand(CreateContainerRequest request) {
        return new CreateContainerCommand(
                request.getName(),
                request.getImage(),
                request.getPorts(),
                request.getVolumes(),
                request.getEnvironmentVariables(),
                request.getCapacityMB()
        );
    }

    public ContainerResponse toResponse(Container container) {
        return new ContainerResponse(
                container.getId(),
                container.getName(),
                container.getImage(),
                container.getPorts(),
                container.getVolumes(),
                container.getEnvironmentVariables(),
                container.getStatus(),
                container.getCapacityMB(),
                container.getCreatedAt(),
                container.getUpdatedAt()
        );
    }

    public List<ContainerResponse> toResponseList(List<Container> containers) {
        return containers.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}
