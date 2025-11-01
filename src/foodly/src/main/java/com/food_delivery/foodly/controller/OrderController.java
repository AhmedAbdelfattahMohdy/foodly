package com.food_delivery.foodly.controller;

import com.food_delivery.foodly.dto.reponse.OrderDetailsResponse;
import com.food_delivery.foodly.dto.request.UpdateOrderStatusRequest;
import com.food_delivery.foodly.entity.User;
import com.food_delivery.foodly.enums.Role;
import com.food_delivery.foodly.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private com.food_delivery.foodly.resolver.CurrentUserResolver currentUserResolver;

    @PatchMapping("/{orderId}/status")
    public ResponseEntity<OrderDetailsResponse> updateOrderStatus(@PathVariable Long orderId, @RequestBody UpdateOrderStatusRequest request) {
        User currentUser = currentUserResolver.getCurrentUser();
        OrderDetailsResponse response = orderService.updateOrderStatus(orderId, request, currentUser);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<OrderDetailsResponse>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }
}

