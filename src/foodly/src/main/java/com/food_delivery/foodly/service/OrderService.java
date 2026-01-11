package com.food_delivery.foodly.service;

import com.food_delivery.foodly.dto.response.OrderResponse;
import com.food_delivery.foodly.dto.request.PlaceOrderRequest;

import java.util.List;

import com.food_delivery.foodly.entity.Order;
import com.food_delivery.foodly.entity.OrderItem;

import java.util.List;

public interface OrderService {
    OrderResponse placeOrder(PlaceOrderRequest placeOrderRequest);
    OrderResponse getOrderById(Long orderId);
    List<OrderResponse> getCustomerOrders(Long customerId);
    OrderResponse cancelOrder(Long orderId);
    OrderResponse updateOrderStatus(Long orderId, String status);
    Object getOrderHistory(Long customerId, int page, int size);
    Order getOrderSummary(Long orderId);

    List<OrderItem> getOrderItems(Long orderId);
}
