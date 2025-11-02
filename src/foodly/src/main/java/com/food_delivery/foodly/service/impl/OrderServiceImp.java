package com.food_delivery.foodly.service.impl;

import com.food_delivery.foodly.entity.Order;
import com.food_delivery.foodly.entity.OrderItem;
import com.food_delivery.foodly.exception.custom.OrderNotFoundException;
import com.food_delivery.foodly.repository.OrderItemRepository;
import com.food_delivery.foodly.repository.OrderRepository;
import com.food_delivery.foodly.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImp implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;


    @Override
    public Order getOrderSummary(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(
                        () -> new OrderNotFoundException(orderId)
                );
    }

    @Override
    public List<OrderItem> getOrderItems(Long orderId) {
        return orderItemRepository.findOrderById(orderId);
    }

}
