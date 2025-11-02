package com.food_delivery.foodly.dto.reponse;

import com.food_delivery.foodly.entity.CartItem;
import com.food_delivery.foodly.entity.OrderStatus;
import lombok.*;

import java.util.Date;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {

    private Long Id;
    private Long customerId;
    private Long restaurantId;

    private List<CartItem> items;
    private Double totalPrice;
    private Date createdAt;
    private OrderStatus orderStatus;
    private String deliveryAddress;

}
