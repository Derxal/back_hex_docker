package com.example.demo.infrastructure.adapter;

import com.example.demo.application.port.out.ContainerRepository;
import com.example.demo.domain.model.Container;
import com.example.demo.domain.model.ContainerStatus;
import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.api.command.CreateContainerResponse;
import com.github.dockerjava.api.command.InspectContainerResponse;
import com.github.dockerjava.api.exception.NotFoundException;
import com.github.dockerjava.api.model.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Adaptador que gestiona contenedores Docker reales usando Docker Java SDK
 */
@Component
public class DockerContainerAdapter implements ContainerRepository {

    private final DockerClient dockerClient;

    public DockerContainerAdapter(DockerClient dockerClient) {
        this.dockerClient = dockerClient;
    }

    @Override
    public Container save(Container container) {
        try {
            // Crear mapeo de puertos
            ExposedPort[] exposedPorts = parseExposedPorts(container.getPorts());
            Ports portBindings = parsePortBindings(container.getPorts());

            // Crear mapeo de volúmenes
            List<Bind> binds = parseVolumes(container.getVolumes());

            // Crear variables de entorno
            List<String> envVars = parseEnvironmentVariables(container.getEnvironmentVariables());

            // Crear el contenedor
            CreateContainerResponse response = dockerClient.createContainerCmd(container.getImage())
                    .withName(container.getName())
                    .withExposedPorts(exposedPorts)
                    .withHostConfig(
                            HostConfig.newHostConfig()
                                    .withPortBindings(portBindings)
                                    .withBinds(binds)
                                    .withMemory(container.getCapacityMB() != null ?
                                            container.getCapacityMB() * 1024L * 1024L : null)
                    )
                    .withEnv(envVars)
                    .exec();

            String containerId = response.getId();

            // Iniciar el contenedor
            dockerClient.startContainerCmd(containerId).exec();

            // Retornar el contenedor con el ID de Docker
            return Container.builder()
                    .id(containerId)
                    .name(container.getName())
                    .image(container.getImage())
                    .ports(container.getPorts())
                    .volumes(container.getVolumes())
                    .environmentVariables(container.getEnvironmentVariables())
                    .status(ContainerStatus.RUNNING)
                    .capacityMB(container.getCapacityMB())
                    .createdAt(LocalDateTime.now())
                    .updatedAt(LocalDateTime.now())
                    .build();

        } catch (Exception e) {
            throw new RuntimeException("Error creating Docker container: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Container> findById(String id) {
        try {
            InspectContainerResponse response = dockerClient.inspectContainerCmd(id).exec();
            return Optional.of(mapToContainer(response));
        } catch (NotFoundException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new RuntimeException("Error inspecting Docker container: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Container> findByName(String name) {
        try {
            List<com.github.dockerjava.api.model.Container> containers = dockerClient.listContainersCmd()
                    .withShowAll(true)
                    .withNameFilter(List.of(name))
                    .exec();

            if (containers.isEmpty()) {
                return Optional.empty();
            }

            return findById(containers.get(0).getId());
        } catch (Exception e) {
            throw new RuntimeException("Error finding Docker container by name: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Container> findAll() {
        try {
            List<com.github.dockerjava.api.model.Container> dockerContainers = dockerClient.listContainersCmd()
                    .withShowAll(true)
                    .exec();

            return dockerContainers.stream()
                    .map(c -> findById(c.getId()))
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Error listing Docker containers: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean deleteById(String id) {
        try {
            // Detener el contenedor si está corriendo
            try {
                dockerClient.stopContainerCmd(id).exec();
            } catch (Exception e) {
                // Ignorar si ya está detenido
            }

            // Eliminar el contenedor
            dockerClient.removeContainerCmd(id).exec();
            return true;
        } catch (NotFoundException e) {
            return false;
        } catch (Exception e) {
            throw new RuntimeException("Error deleting Docker container: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean existsByName(String name) {
        try {
            List<com.github.dockerjava.api.model.Container> containers = dockerClient.listContainersCmd()
                    .withShowAll(true)
                    .withNameFilter(List.of(name))
                    .exec();

            return !containers.isEmpty();
        } catch (Exception e) {
            throw new RuntimeException("Error checking Docker container existence: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Container> findAllActive() {
        try {
            List<com.github.dockerjava.api.model.Container> dockerContainers = dockerClient.listContainersCmd()
                    .withShowAll(false)  // Solo contenedores en ejecución
                    .exec();

            return dockerContainers.stream()
                    .map(c -> findById(c.getId()))
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Error listing active Docker containers: " + e.getMessage(), e);
        }
    }

    @Override
    public Container start(String id) {
        try {
            // Verificar que el contenedor existe
            InspectContainerResponse response = dockerClient.inspectContainerCmd(id).exec();

            // Si ya está corriendo, retornar sin hacer nada
            if (response.getState() != null && response.getState().getRunning()) {
                return mapToContainer(response);
            }

            // Iniciar el contenedor
            dockerClient.startContainerCmd(id).exec();

            // Retornar el contenedor actualizado
            InspectContainerResponse updatedResponse = dockerClient.inspectContainerCmd(id).exec();
            return mapToContainer(updatedResponse);

        } catch (NotFoundException e) {
            throw new RuntimeException("Container not found: " + id, e);
        } catch (Exception e) {
            throw new RuntimeException("Error starting Docker container: " + e.getMessage(), e);
        }
    }

    @Override
    public Container stop(String id) {
        try {
            // Verificar que el contenedor existe
            InspectContainerResponse response = dockerClient.inspectContainerCmd(id).exec();

            // Si ya está detenido, retornar sin hacer nada
            if (response.getState() != null && !response.getState().getRunning()) {
                return mapToContainer(response);
            }

            // Detener el contenedor
            dockerClient.stopContainerCmd(id).exec();

            // Retornar el contenedor actualizado
            InspectContainerResponse updatedResponse = dockerClient.inspectContainerCmd(id).exec();
            return mapToContainer(updatedResponse);

        } catch (NotFoundException e) {
            throw new RuntimeException("Container not found: " + id, e);
        } catch (Exception e) {
            throw new RuntimeException("Error stopping Docker container: " + e.getMessage(), e);
        }
    }

    // Métodos auxiliares para parsear configuraciones

    private ExposedPort[] parseExposedPorts(List<String> ports) {
        if (ports == null || ports.isEmpty()) {
            return new ExposedPort[0];
        }

        return ports.stream()
                .map(port -> {
                    String[] parts = port.split(":");
                    String containerPort = parts.length > 1 ? parts[1] : parts[0];
                    return ExposedPort.tcp(Integer.parseInt(containerPort));
                })
                .toArray(ExposedPort[]::new);
    }

    private Ports parsePortBindings(List<String> ports) {
        Ports portBindings = new Ports();

        if (ports == null || ports.isEmpty()) {
            return portBindings;
        }

        for (String port : ports) {
            String[] parts = port.split(":");
            if (parts.length == 2) {
                int hostPort = Integer.parseInt(parts[0]);
                int containerPort = Integer.parseInt(parts[1]);
                portBindings.bind(ExposedPort.tcp(containerPort), Ports.Binding.bindPort(hostPort));
            }
        }

        return portBindings;
    }

    private List<Bind> parseVolumes(List<String> volumes) {
        if (volumes == null || volumes.isEmpty()) {
            return new ArrayList<>();
        }

        return volumes.stream()
                .map(vol -> {
                    if (vol.contains(":")) {
                        String[] parts = vol.split(":");
                        return new Bind(parts[0], new Volume(parts[1]));
                    } else {
                        return new Bind(vol, new Volume(vol));
                    }
                })
                .collect(Collectors.toList());
    }

    private List<String> parseEnvironmentVariables(Map<String, String> envVars) {
        if (envVars == null || envVars.isEmpty()) {
            return new ArrayList<>();
        }

        return envVars.entrySet().stream()
                .map(entry -> entry.getKey() + "=" + entry.getValue())
                .collect(Collectors.toList());
    }

    private Container mapToContainer(InspectContainerResponse response) {
        // Mapear puertos
        List<String> ports = new ArrayList<>();
        if (response.getNetworkSettings() != null && response.getNetworkSettings().getPorts() != null) {
            response.getNetworkSettings().getPorts().getBindings().forEach((exposedPort, bindings) -> {
                if (bindings != null) {
                    for (Ports.Binding binding : bindings) {
                        ports.add(binding.getHostPortSpec() + ":" + exposedPort.getPort());
                    }
                }
            });
        }

        // Mapear volúmenes
        List<String> volumes = new ArrayList<>();
        if (response.getMounts() != null) {
            volumes = response.getMounts().stream()
                    .map(mount -> mount.getSource() + ":" + mount.getDestination())
                    .collect(Collectors.toList());
        }

        // Mapear variables de entorno
        Map<String, String> envVars = new HashMap<>();
        if (response.getConfig() != null && response.getConfig().getEnv() != null) {
            for (String env : response.getConfig().getEnv()) {
                String[] parts = env.split("=", 2);
                if (parts.length == 2) {
                    envVars.put(parts[0], parts[1]);
                }
            }
        }

        // Mapear estado
        ContainerStatus status = ContainerStatus.CREATED;
        if (response.getState() != null) {
            if (response.getState().getRunning()) {
                status = ContainerStatus.RUNNING;
            } else if (response.getState().getPaused()) {
                status = ContainerStatus.PAUSED;
            } else {
                status = ContainerStatus.STOPPED;
            }
        }

        // Mapear memoria
        Integer capacityMB = null;
        if (response.getHostConfig() != null && response.getHostConfig().getMemory() != null) {
            capacityMB = (int) (response.getHostConfig().getMemory() / (1024 * 1024));
        }

        // Mapear fechas - Docker devuelve la fecha como String en formato ISO 8601
        LocalDateTime createdAt;
        try {
            if (response.getCreated() != null && !response.getCreated().isEmpty()) {
                createdAt = LocalDateTime.parse(response.getCreated().substring(0, 19));
            } else {
                createdAt = LocalDateTime.now();
            }
        } catch (Exception e) {
            createdAt = LocalDateTime.now();
        }

        // Nombre sin la barra inicial que agrega Docker
        String name = response.getName().startsWith("/") ?
                response.getName().substring(1) : response.getName();

        return Container.builder()
                .id(response.getId())
                .name(name)
                .image(response.getConfig().getImage())
                .ports(ports)
                .volumes(volumes)
                .environmentVariables(envVars)
                .status(status)
                .capacityMB(capacityMB)
                .createdAt(createdAt)
                .updatedAt(LocalDateTime.now())
                .build();
    }
}
