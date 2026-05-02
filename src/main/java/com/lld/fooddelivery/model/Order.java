package com.lld.fooddelivery.model;

import com.lld.fooddelivery.enums.DeliveryAgentStatus;
import com.lld.fooddelivery.enums.OrderStatus;
import com.lld.fooddelivery.observer.OrderObserver;
import java.util.*;

public class Order {
    private final String orderId;
    private final String customerId;
    private final Restaurant restaurant;
    private final List<CartItem> items;
    private final double totalAmount;
    private OrderStatus status;
    private DeliveryAgent deliveryAgent;
    private final List<OrderObserver> observers = new ArrayList<>();

    public Order(String customerId, Restaurant restaurant, List<CartItem> items) {
        this.orderId = "ORD-" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
        this.customerId=customerId; this.restaurant=restaurant;
        this.items = new ArrayList<>(items);
        this.totalAmount = items.stream().mapToDouble(CartItem::getSubtotal).sum();
        this.status = OrderStatus.PLACED;
    }

    public void addObserver(OrderObserver obs) { observers.add(obs); }

    private void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
        observers.forEach(obs -> obs.onStatusChange(orderId, newStatus));
    }

    public void accept()   { updateStatus(OrderStatus.ACCEPTED); }
    public void prepare()  { updateStatus(OrderStatus.PREPARING); }

    public void assignAgent(DeliveryAgent agent) {
        this.deliveryAgent = agent;
        agent.setStatus(DeliveryAgentStatus.ON_DELIVERY);
        updateStatus(OrderStatus.OUT_FOR_DELIVERY);
    }

    public void deliver() {
        if (deliveryAgent != null) deliveryAgent.setStatus(DeliveryAgentStatus.AVAILABLE);
        updateStatus(OrderStatus.DELIVERED);
    }

    public void cancel() { updateStatus(OrderStatus.CANCELLED); }

    public String getOrderId() { return orderId; }
    public double getTotalAmount() { return totalAmount; }
    public OrderStatus getStatus() { return status; }

    @Override public String toString() {
        return "Order[" + orderId + "] " + restaurant.getName() + " | Rs" + totalAmount + " | " + status;
    }
}
