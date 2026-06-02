package com.sa.LoadBalancerAlgorithms.manual;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class RoundRobin {

    private List<String> servers;
    private AtomicInteger index;

    public RoundRobin(List<String> servers){
        this.servers=servers;
        this.index=new AtomicInteger(-1);
    }

    public String getNextServer(){
        int currentIndex=index.incrementAndGet()%servers.size();
        return servers.get(currentIndex);
    }

//    public static void main(String[] args) {
//        List<String>servers=List.of("server1","server2","server3");
//        RoundRobin roundRobin=new RoundRobin(servers);
//
//        for(int i=0;i<6;i++){
//            System.out.println(roundRobin.getNextServer());
//        }
//    }

}
