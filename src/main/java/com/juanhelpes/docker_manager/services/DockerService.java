package com.juanhelpes.docker_manager.services;

import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.api.model.Container;
import com.github.dockerjava.api.model.Image;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DockerService {

    private DockerClient dockerClient;

    public DockerService(DockerClient dockerClient) {
        this.dockerClient = dockerClient;
    }

    public List <Container> listContainers(boolean all){
        return dockerClient.listContainersCmd().withShowAll(all).exec();
    }

    public List <Image> ListImages(){
        return dockerClient.listImagesCmd().exec();
    }

    public List <Image> filterImages(String name){
        return dockerClient.listImagesCmd().withImageNameFilter(name).exec();
    }

    public void startContainer(String containerId){
        dockerClient.startContainerCmd(containerId).exec();
    }

    public void stopContainer(String containerId){
        dockerClient.stopContainerCmd(containerId).exec();
    }

    public void deleteContainer(String containerId){
        dockerClient.removeContainerCmd(containerId).exec();
    }

    public void createContainer(String imageName){
        dockerClient.createContainerCmd(imageName).exec();
    }
}
