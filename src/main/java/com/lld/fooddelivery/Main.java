package com.lld.fooddelivery;

import com.lld.fooddelivery.model.*;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        FoodDeliveryService service = new FoodDeliveryService();

        Restaurant r1 = new Restaurant("R1", "Spice Garden", "Indian");
        r1.addMenuItem(new MenuItem("I1", "Butter Chicken", 320));
        r1.addMenuItem(new MenuItem("I2", "Garlic Naan",     60));
        r1.addMenuItem(new MenuItem("I3", "Mango Lassi",     80));
        service.addRestaurant(r1);

        service.addAgent(new DeliveryAgent("A1", "Raju"));
        service.addAgent(new DeliveryAgent("A2", "Mohan"));

        Order order = service.placeOrder("Akshay", "R1", Map.of("I1", 2, "I2", 4, "I3", 1));
        String oid = order.getOrderId();

        service.acceptOrder(oid);
        service.startPreparing(oid);
        service.assignDeliveryAgent(oid);
        service.deliverOrder(oid);

        System.out.println("\nFinal: " + order);
    }
}
