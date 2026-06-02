package com.sa.LoadBalancerAlgorithms.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/server1")
public class Server1Controller {

    @GetMapping("/hello")
    public String hello(){
        return "Response from Server 1";
    }
}
