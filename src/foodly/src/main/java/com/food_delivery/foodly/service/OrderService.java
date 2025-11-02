package com.food_delivery.foodly.service;

import com.food_delivery.foodly.entity.Order;
import com.food_delivery.foodly.entity.OrderItem;

import java.util.List;

public interface OrderService {
    Order getOrderSummary(Long orderId);

    List<OrderItem> getOrderItems(Long orderId);
}
