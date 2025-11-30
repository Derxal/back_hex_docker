package com.example.demo.infrastructure.controller;

import com.example.demo.application.port.in.CreatePreconfiguredContainerCommand;
import com.example.demo.application.port.in.CreatePreconfiguredContainerUseCase;
import com.example.demo.application.service.CreatePreconfiguredContainerService;
import com.example.demo.domain.model.Container;
import com.example.demo.infrastructure.dto.ContainerResponse;
import com.example.demo.infrastructure.dto.CreatePreconfiguredContainerRequest;
import com.example.demo.infrastructure.mapper.ContainerMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/containers/")
public class PreconfiguredContainerController {

    private static final Logger logger = LoggerFactory.getLogger(PreconfiguredContainerController.class);

    private final CreatePreconfiguredContainerUseCase createPreconfiguredContainerUseCase;
    private final CreatePreconfiguredContainerService createPreconfiguredContainerService;
    private final ContainerMapper containerMapper;

    public PreconfiguredContainerController(
            CreatePreconfiguredContainerUseCase createPreconfiguredContainerUseCase,
            CreatePreconfiguredContainerService createPreconfiguredContainerService,
            ContainerMapper containerMapper) {
        this.createPreconfiguredContainerUseCase = createPreconfiguredContainerUseCase;
        this.createPreconfiguredContainerService = createPreconfiguredContainerService;
        this.containerMapper = containerMapper;
    }

    /**
     * Crea un contenedor Nginx con configuración por defecto
     * @param name Nombre del contenedor
     * @param port Puerto externo a mapear (opcional, por defecto 80)
     */
    @PostMapping("/nginx/{name}")
    public ResponseEntity<ContainerResponse> createNginx(
            @PathVariable String name,
            @RequestParam(required = false, defaultValue = "80") Integer port) {
        return createNginxWithPort("nginx", name, port);
    }

    /**
     * Crea un contenedor Nginx con configuración personalizada o puerto específico
     */
    @PostMapping("/nginx")
    public ResponseEntity<ContainerResponse> createNginxWithConfig(
            @RequestBody CreatePreconfiguredContainerRequest request) {

        logger.info("=== INICIO - POST /api/containers/nginx ===");
        logger.info("Request recibido - name: {}, port: {}, customConfig: {}",
            request.getName(), request.getPort(), request.getCustomConfig());

        // Si solo se especifica puerto (sin customConfig completo)
        if (request.getPort() != null && request.getCustomConfig() == null) {
            logger.info("Creando Nginx con puerto personalizado: {} para contenedor: {}",
                request.getPort(), request.getName());
            return createNginxWithPort("nginx", request.getName(), request.getPort());
        }

        logger.info("Creando Nginx con configuración completa para contenedor: {}", request.getName());
        return createPreconfiguredContainer("nginx", request.getName(), request.getCustomConfig());
    }

    /**
     * Crea un contenedor N8n con configuración por defecto
     * @param name Nombre del contenedor
     * @param port Puerto externo a mapear (opcional, por defecto 5678)
     */
    @PostMapping("/n8n/{name}")
    public ResponseEntity<ContainerResponse> createN8n(
            @PathVariable String name,
            @RequestParam(required = false, defaultValue = "5678") Integer port) {
        return createN8nWithPort("n8n", name, port);
    }

    /**
     * Crea un contenedor N8n con configuración personalizada o puerto específico
     */
    @PostMapping("/n8n")
    public ResponseEntity<ContainerResponse> createN8nWithConfig(
            @RequestBody CreatePreconfiguredContainerRequest request) {

        // Si solo se especifica puerto (sin customConfig completo)
        if (request.getPort() != null && request.getCustomConfig() == null) {
            return createN8nWithPort("n8n", request.getName(), request.getPort());
        }

        return createPreconfiguredContainer("n8n", request.getName(), request.getCustomConfig());
    }

    /**
     * Obtiene los tipos de contenedores pre-configurados disponibles
     */
    @GetMapping("/types")
    public ResponseEntity<List<String>> getAvailableTypes() {
        List<String> types = createPreconfiguredContainerService.getAvailableContainerTypes();
        return ResponseEntity.ok(types);
    }

    /**
     * Método auxiliar para crear contenedores pre-configurados
     */
    private ResponseEntity<ContainerResponse> createPreconfiguredContainer(
            String type, String name, com.example.demo.domain.factory.ContainerConfig customConfig) {
        logger.info("-> createPreconfiguredContainer - type: {}, name: {}, customConfig: {}", type, name, customConfig);

        try {
            CreatePreconfiguredContainerCommand command =
                    new CreatePreconfiguredContainerCommand(type, name, customConfig);
            logger.info("-> Ejecutando use case para crear contenedor...");

            Container container = createPreconfiguredContainerUseCase.execute(command);
            logger.info("-> Contenedor creado exitosamente - ID: {}, Name: {}", container.getId(), container.getName());

            ContainerResponse response = containerMapper.toResponse(container);
            logger.info("=== FIN - Respuesta exitosa ===");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            logger.error("=== ERROR al crear contenedor ===");
            logger.error("Tipo: {}", e.getClass().getName());
            logger.error("Mensaje: {}", e.getMessage());
            logger.error("Stack trace:", e);
            throw e;
        }
    }

    /**
     * Método auxiliar para crear contenedor Nginx con puerto personalizado
     */
    private ResponseEntity<ContainerResponse> createNginxWithPort(String type, String name, Integer port) {
        logger.info("-> createNginxWithPort - type: {}, name: {}, port: {}", type, name, port);

        // Si es el puerto por defecto (80), usar configuración por defecto
        if (port == 80) {
            logger.info("-> Puerto es 80 (por defecto), usando configuración estándar");
            return createPreconfiguredContainer(type, name, null);
        }

        // Si es otro puerto, crear configuración personalizada
        logger.info("-> Puerto personalizado {}, creando configuración custom", port);
        com.example.demo.domain.factory.ContainerConfig config =
                new com.example.demo.domain.factory.ContainerConfig();
        config.setAdditionalPorts(List.of(port + ":80"));
        return createPreconfiguredContainer(type, name, config);
    }

    /**
     * Método auxiliar para crear contenedor N8n con puerto personalizado
     */
    private ResponseEntity<ContainerResponse> createN8nWithPort(String type, String name, Integer port) {
        // Si es el puerto por defecto (5678), usar configuración por defecto
        if (port == 5678) {
            return createPreconfiguredContainer(type, name, null);
        }

        // Si es otro puerto, crear configuración personalizada
        com.example.demo.domain.factory.ContainerConfig config =
                new com.example.demo.domain.factory.ContainerConfig();
        config.setAdditionalPorts(List.of(port + ":5678"));
        return createPreconfiguredContainer(type, name, config);
    }
}
