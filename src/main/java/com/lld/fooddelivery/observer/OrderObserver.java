package com.lld.fooddelivery.observer;

import com.lld.fooddelivery.enums.OrderStatus;

public interface OrderObserver {
    void onStatusChange(String orderId, OrderStatus status);
}
