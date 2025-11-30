package com.example.demo.infrastructure.controller;

import com.example.demo.application.port.in.DeleteContainerUseCase;
import com.example.demo.application.port.in.FindActiveContainersUseCase;
import com.example.demo.application.port.in.FindAllContainersUseCase;
import com.example.demo.application.port.in.FindContainerByIdUseCase;
import com.example.demo.application.port.in.StartContainerUseCase;
import com.example.demo.application.port.in.StopContainerUseCase;
import com.example.demo.domain.model.Container;
import com.example.demo.infrastructure.dto.ContainerResponse;
import com.example.demo.infrastructure.mapper.ContainerMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/containers")
public class ContainerController {

    private final FindContainerByIdUseCase findContainerByIdUseCase;
    private final FindAllContainersUseCase findAllContainersUseCase;
    private final FindActiveContainersUseCase findActiveContainersUseCase;
    private final DeleteContainerUseCase deleteContainerUseCase;
    private final StartContainerUseCase startContainerUseCase;
    private final StopContainerUseCase stopContainerUseCase;
    private final ContainerMapper containerMapper;

    public ContainerController(FindContainerByIdUseCase findContainerByIdUseCase,
                               FindAllContainersUseCase findAllContainersUseCase,
                               FindActiveContainersUseCase findActiveContainersUseCase,
                               DeleteContainerUseCase deleteContainerUseCase,
                               StartContainerUseCase startContainerUseCase,
                               StopContainerUseCase stopContainerUseCase,
                               ContainerMapper containerMapper
    ) {
        this.findContainerByIdUseCase = findContainerByIdUseCase;
        this.findAllContainersUseCase = findAllContainersUseCase;
        this.findActiveContainersUseCase = findActiveContainersUseCase;
        this.deleteContainerUseCase = deleteContainerUseCase;
        this.startContainerUseCase = startContainerUseCase;
        this.stopContainerUseCase = stopContainerUseCase;
        this.containerMapper = containerMapper;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContainerResponse> getContainerById(@PathVariable String id) {
        return findContainerByIdUseCase.execute(id)
                .map(containerMapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<ContainerResponse>> getAllContainers() {
        List<Container> containers = findAllContainersUseCase.execute();
        List<ContainerResponse> response = containerMapper.toResponseList(containers);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/active")
    public ResponseEntity<List<ContainerResponse>> getActiveContainers() {
        List<Container> containers = findActiveContainersUseCase.execute();
        List<ContainerResponse> response = containerMapper.toResponseList(containers);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/start")
    public ResponseEntity<ContainerResponse> startContainer(@PathVariable String id) {
        Container container = startContainerUseCase.execute(id);
        ContainerResponse response = containerMapper.toResponse(container);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/stop")
    public ResponseEntity<ContainerResponse> stopContainer(@PathVariable String id) {
        Container container = stopContainerUseCase.execute(id);
        ContainerResponse response = containerMapper.toResponse(container);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContainer(@PathVariable String id) {
        boolean deleted = deleteContainerUseCase.execute(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
