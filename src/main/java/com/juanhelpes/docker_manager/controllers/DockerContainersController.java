package com.juanhelpes.docker_manager.controllers;

import com.github.dockerjava.api.model.Container;
import com.juanhelpes.docker_manager.services.DockerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/container")
public class DockerContainersController {
    private final DockerService dockerService;

    public DockerContainersController(DockerService dockerService){
        this.dockerService = dockerService;
    }

    @GetMapping("")
    public List<Container> listContainers(@RequestParam boolean all){
        return dockerService.listContainers(all);
    }

    @PostMapping("/{id}/start")
    public void startContainer(@PathVariable String id){
        dockerService.startContainer(id);
    }

    @PostMapping("/{id}/stop")
    public void stopContainer(@PathVariable String id){
        dockerService.stopContainer(id);
    }

    @DeleteMapping("/{id}")
    public void deleteContainer(@PathVariable String id){
        dockerService.deleteContainer(id);
    }

    @PostMapping("")
    public void createContainer(@PathVariable String imageName){
        dockerService.createContainer(imageName);
    }
}
