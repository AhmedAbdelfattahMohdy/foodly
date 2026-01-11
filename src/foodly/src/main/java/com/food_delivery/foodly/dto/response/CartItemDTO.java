package com.food_delivery.foodly.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDTO {

    private Long cartItemId;
    private Long menuItemId;
    private String menuItemName;
    private Integer quantity;
    private String specialInstructions;
    private BigDecimal unitPrice;
    private BigDecimal totalPrice;
}
