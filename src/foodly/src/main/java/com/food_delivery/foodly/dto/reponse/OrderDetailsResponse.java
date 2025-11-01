package com.food_delivery.foodly.dto.reponse;

import com.food_delivery.foodly.entity.OrderItem;
import lombok.Data;

import java.util.List;

@Data
public class OrderDetailsResponse {
    private Long orderId;
    private String status;
    private Long customerId;
    private Long restaurantAdminId;
    private Long deliveryDriverId;
    private List<OrderItem> items;
}
