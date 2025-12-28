package com.food_delivery.foodly.service;

import com.food_delivery.foodly.dto.response.CartDTO;
import com.food_delivery.foodly.dto.response.CartItemDTO;
import com.food_delivery.foodly.dto.response.ModifyCartItemResponse;
import com.food_delivery.foodly.dto.request.CartItemRequestDTO;
import com.food_delivery.foodly.dto.request.ModifyCartItemRequest;

public interface CartService {
    ModifyCartItemResponse modifyCartItem(Long cartItemId, ModifyCartItemRequest request, Long userId);
     CartDTO deleteCartItem (Long customerId, Long cartItemId);

     void clearCart(Long cartId);
     CartItemDTO addCartItem(CartItemRequestDTO cartItemRequest);


}
