package com.lld.fooddelivery.observer;

import com.lld.fooddelivery.enums.OrderStatus;

public class CustomerNotifier implements OrderObserver {
    private final String customerName;

    public CustomerNotifier(String customerName) { this.customerName = customerName; }

    @Override public void onStatusChange(String orderId, OrderStatus status) {
        System.out.printf("  [SMS -> %s] Order %s is now: %s%n", customerName, orderId, status);
    }
}
