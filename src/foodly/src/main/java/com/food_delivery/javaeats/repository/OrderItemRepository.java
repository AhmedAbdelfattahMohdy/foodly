package com.food_delivery.javaeats.repository;

import com.food_delivery.javaeats.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface OrderItemRepository extends JpaRepository <OrderItem, Long> {
}
