package com.food_delivery.foodly.controller;


import com.food_delivery.foodly.dto.response.OrderResponse;
import com.food_delivery.foodly.dto.request.PlaceOrderRequest;
import com.food_delivery.foodly.service.OrderService;
import com.food_delivery.foodly.util.dto.GenericApiResponse;
import lombok.AllArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/place")
    public ResponseEntity<GenericApiResponse> placeOrder(@Valid @RequestBody PlaceOrderRequest placeOrderRequest) {
        OrderResponse orderResponse = orderService.placeOrder(placeOrderRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new GenericApiResponse(orderResponse,true, null));
    }
}
