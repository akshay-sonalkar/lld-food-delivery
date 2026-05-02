package com.lld.fooddelivery;

import com.lld.fooddelivery.enums.DeliveryAgentStatus;
import com.lld.fooddelivery.model.*;
import com.lld.fooddelivery.observer.CustomerNotifier;
import java.util.*;

public class FoodDeliveryService {
    private final Map<String, Restaurant>    restaurants = new HashMap<>();
    private final Map<String, DeliveryAgent> agents      = new HashMap<>();
    private final Map<String, Order>         orders      = new HashMap<>();

    public void addRestaurant(Restaurant r) { restaurants.put(r.getRestaurantId(), r); }
    public void addAgent(DeliveryAgent a)   { agents.put(a.getAgentId(), a); }

    public Order placeOrder(String customerId, String restaurantId, Map<String, Integer> itemQuantities) {
        Restaurant restaurant = restaurants.get(restaurantId);
        if (restaurant == null) throw new IllegalArgumentException("Restaurant not found");

        List<CartItem> items = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : itemQuantities.entrySet()) {
            MenuItem item = restaurant.getItem(entry.getKey())
                .orElseThrow(() -> new RuntimeException("Item not found: " + entry.getKey()));
            items.add(new CartItem(item, entry.getValue()));
        }

        Order order = new Order(customerId, restaurant, items);
        order.addObserver(new CustomerNotifier(customerId));
        orders.put(order.getOrderId(), order);
        System.out.println("Order placed: " + order);
        items.forEach(i -> System.out.println("  " + i));
        return order;
    }

    public void acceptOrder(String orderId) { getOrder(orderId).accept(); }
    public void startPreparing(String orderId) { getOrder(orderId).prepare(); }

    public void assignDeliveryAgent(String orderId) {
        DeliveryAgent agent = agents.values().stream()
            .filter(a -> a.getStatus()==DeliveryAgentStatus.AVAILABLE).findFirst()
            .orElseThrow(() -> new RuntimeException("No available delivery agent"));
        getOrder(orderId).assignAgent(agent);
        System.out.println("  Assigned: " + agent);
    }

    public void deliverOrder(String orderId) { getOrder(orderId).deliver(); }

    private Order getOrder(String id) {
        Order o = orders.get(id);
        if (o == null) throw new IllegalArgumentException("Order not found: " + id);
        return o;
    }
}
