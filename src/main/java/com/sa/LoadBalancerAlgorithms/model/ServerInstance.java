package com.sa.LoadBalancerAlgorithms.model;

public class ServerInstance {

    private String url;
    private int activeConnections;

    public ServerInstance(String url){
        this.url=url;
    }

    public String getUrl(){
        return url;
    }

    public int getActiveConnections() {
        return activeConnections;
    }
    public void incrementConnections(){
        activeConnections++;
    }

    public void decrementConnection(){
        activeConnections--;
    }
}
