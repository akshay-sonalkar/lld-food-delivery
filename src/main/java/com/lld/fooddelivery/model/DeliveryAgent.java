package com.lld.fooddelivery.model;

import com.lld.fooddelivery.enums.DeliveryAgentStatus;

public class DeliveryAgent {
    private final String agentId;
    private final String name;
    private DeliveryAgentStatus status;
    private double rating;

    public DeliveryAgent(String agentId, String name) {
        this.agentId=agentId; this.name=name;
        this.status=DeliveryAgentStatus.AVAILABLE; this.rating=5.0;
    }

    public String getAgentId() { return agentId; }
    public String getName() { return name; }
    public DeliveryAgentStatus getStatus() { return status; }
    public void setStatus(DeliveryAgentStatus s) { this.status = s; }

    @Override public String toString() { return "Agent[" + agentId + "] " + name; }
}
