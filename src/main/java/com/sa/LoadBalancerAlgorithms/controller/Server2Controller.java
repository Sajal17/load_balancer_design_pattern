package com.sa.LoadBalancerAlgorithms.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/server2")
public class Server2Controller {

    @GetMapping("/hello")
    public String hello(){
        return "Response from server 2";
    }
}
