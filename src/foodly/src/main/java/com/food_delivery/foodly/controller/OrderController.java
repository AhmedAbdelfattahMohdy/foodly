package com.food_delivery.foodly.controller;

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
