package com.sa.LoadBalancerAlgorithms.controller;

import com.sa.LoadBalancerAlgorithms.model.ServerInstance;
import com.sa.LoadBalancerAlgorithms.service.LoadBalancerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/lb")
public class LoadBalancerController {

    private final LoadBalancerService service;
    private final RestTemplate restTemplate;

    public LoadBalancerController(LoadBalancerService service,RestTemplate restTemplate){
        this.service=service;
        this.restTemplate=restTemplate;
    }

    @GetMapping("/hello")
    public String hello(){
        ServerInstance server=service.getServer();

        String url = server.getUrl() + "/hello";
        System.out.println("Calling: " + url);

        return restTemplate.getForObject(url, String.class);
    }
}
