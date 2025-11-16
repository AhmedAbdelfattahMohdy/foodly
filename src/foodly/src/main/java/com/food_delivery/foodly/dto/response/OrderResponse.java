package com.food_delivery.foodly.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {
    private Long orderId;
    private String orderStatus;
    private Double totalPrice;
    private String deliveryAddress;
    private Long customerId;
    private Long restaurantId;
    private String createdAt;
    private String updatedAt;
}