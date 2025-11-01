package com.food_delivery.foodly.service.impl;

import com.food_delivery.foodly.entity.CartItem;
import com.food_delivery.foodly.repository.CartItemRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CartItemServiceImpl
{
    private final CartItemRepository cartItemRepository;


    public CartItem getById(Long itemId)
    {
        return cartItemRepository.findByIdWithCart(itemId);
    }
}
