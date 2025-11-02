package com.food_delivery.foodly.dto.request;

import com.food_delivery.foodly.entity.CartItem;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {
    private Long cartId;
    private Long customerId;
    private Long restaurantId;
    private String deliveryAddress;
}
