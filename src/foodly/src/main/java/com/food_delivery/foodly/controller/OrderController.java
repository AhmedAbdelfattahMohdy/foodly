package com.food_delivery.foodly.controller;

<<<<<<< HEAD
import com.food_delivery.foodly.dto.reponse.OrderDTO;
import com.food_delivery.foodly.dto.request.OrderRequest;
import com.food_delivery.foodly.util.dto.GenericApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/order")
public class OrderController {

    @PostMapping
    public ResponseEntity<GenericApiResponse> placeOrder(@RequestBody OrderRequest request)
    {
        OrderDTO response = OrderDTO.builder()
                .customerId(request.getCustomerId())
                .restaurantId(request.getRestaurantId())
                .deliveryAddress(request.getDeliveryAddress())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(new GenericApiResponse(response,true,null));

    }
}
=======
import com.food_delivery.foodly.dto.reponse.OrderDetailsResponse;
import com.food_delivery.foodly.dto.request.UpdateOrderStatusRequest;
import com.food_delivery.foodly.entity.User;
import com.food_delivery.foodly.enums.Role;
import com.food_delivery.foodly.service.OrderService;
import com.food_delivery.foodly.util.dto.GenericApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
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
    public ResponseEntity<GenericApiResponse> updateOrderStatus(@PathVariable Long orderId, @RequestBody UpdateOrderStatusRequest request) {
        var currentUser = currentUserResolver.getCurrentUser();

        if (currentUser.isEmpty()){
           var genericApiResponse = GenericApiResponse
                   .error(HttpStatus.FORBIDDEN.value(), "Forbidden", "You are not authorized.");
           return ResponseEntity.status(HttpStatus.FORBIDDEN).body(genericApiResponse);
        }

        OrderDetailsResponse response = orderService.updateOrderStatus(orderId, request, currentUser.get());

        return ResponseEntity.ok(GenericApiResponse.success(response));
    }

    @GetMapping
    public ResponseEntity<GenericApiResponse> getAllOrders() {
        return ResponseEntity.ok(GenericApiResponse.success(orderService.getAllOrders()));
    }
}

>>>>>>> bad66fa1fe3a49f7c243293290ca4915d0404f7e
