package com.food_delivery.javaeats.service.impl;

import com.food_delivery.javaeats.entity.CartItem;
import com.food_delivery.javaeats.repository.CartItemRepository;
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
