package com.food_delivery.foodly.service;

import com.food_delivery.foodly.dto.reponse.OrderResponse;
import com.food_delivery.foodly.dto.request.PlaceOrderRequest;

import java.util.List;

public interface OrderService {
    OrderResponse placeOrder(PlaceOrderRequest placeOrderRequest);
    OrderResponse getOrderById(Long orderId);
    List<OrderResponse> getCustomerOrders(Long customerId);
    OrderResponse cancelOrder(Long orderId);
    OrderResponse updateOrderStatus(Long orderId, String status);
}
