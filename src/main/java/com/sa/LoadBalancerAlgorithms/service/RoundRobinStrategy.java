package com.sa.LoadBalancerAlgorithms.service;

import com.sa.LoadBalancerAlgorithms.model.ServerInstance;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class RoundRobinStrategy {
    private final AtomicInteger counter=new AtomicInteger(0);

    public ServerInstance selectServer(List<ServerInstance>servers){
        int index=counter.getAndIncrement()%servers.size();
        return servers.get(index);
    }
}
