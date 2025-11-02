package com.food_delivery.foodly.service;

import com.food_delivery.foodly.dto.reponse.CartDTO;
import com.food_delivery.foodly.dto.reponse.CartItemDTO;
import com.food_delivery.foodly.dto.reponse.ModifyCartItemResponse;
import com.food_delivery.foodly.dto.request.CartItemRequestDTO;
import com.food_delivery.foodly.dto.request.ModifyCartItemRequest;
import com.food_delivery.foodly.entity.Cart;

public interface CartService {
    ModifyCartItemResponse modifyCartItem(Long cartItemId, ModifyCartItemRequest request, Long userId);
     CartDTO deleteCartItem (Long customerId, Long cartItemId);

     void clearCart(Long cartId);
     CartItemDTO addCartItem(CartItemRequestDTO cartItemRequest);

}
