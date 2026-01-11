package com.food_delivery.foodly.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor


public class CartItemRequestDTO {
    private Long customerId;
    private Integer quantity;
    private Long menuItemId;
}
