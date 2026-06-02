package com.sa.LoadBalancerAlgorithms.service;

import com.sa.LoadBalancerAlgorithms.model.ServerInstance;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoadBalancerService {

    private final List<ServerInstance>servers=List.of(
            new ServerInstance("http://localhost:8080/server1"),
            new ServerInstance("http://localhost:8080/server2")
    );

    private final RoundRobinStrategy strategy;

    public LoadBalancerService(RoundRobinStrategy strategy){
        this.strategy=strategy;
    }

    public ServerInstance getServer(){
        return strategy.selectServer(servers);
    }
}
