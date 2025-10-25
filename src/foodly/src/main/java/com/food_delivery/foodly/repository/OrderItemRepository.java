package com.food_delivery.foodly.repository;

import com.food_delivery.foodly.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository <OrderItem, Long> {
}
