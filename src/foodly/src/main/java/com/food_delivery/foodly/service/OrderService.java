package com.food_delivery.foodly.service;

import com.food_delivery.foodly.dto.reponse.OrderDetailsResponse;
import com.food_delivery.foodly.dto.request.UpdateOrderStatusRequest;
import com.food_delivery.foodly.entity.User;

import java.util.List;

public interface OrderService {

    public void cancelOrder(Long orderId);

    OrderDetailsResponse updateOrderStatus(Long orderId, UpdateOrderStatusRequest request, User currentUser);
   List<OrderDetailsResponse> getAllOrders();

}
