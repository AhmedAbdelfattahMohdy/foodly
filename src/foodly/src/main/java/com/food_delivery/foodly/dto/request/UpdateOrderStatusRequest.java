package com.food_delivery.foodly.dto.request;

import lombok.Data;

@Data
public class UpdateOrderStatusRequest {
    private String status;
    private String notes;
}
