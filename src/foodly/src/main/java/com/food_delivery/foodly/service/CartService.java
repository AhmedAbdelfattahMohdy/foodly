package com.food_delivery.foodly.service;

import com.food_delivery.foodly.dto.reponse.ModifyCartItemResponse;
import com.food_delivery.foodly.dto.request.ModifyCartItemRequest;

public interface CartService {
    ModifyCartItemResponse modifyCartItem(Long cartItemId, ModifyCartItemRequest request, Long userId);
}
