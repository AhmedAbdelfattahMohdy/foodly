package com.food_delivery.foodly.repository;

import com.food_delivery.foodly.entity.Order;
import com.food_delivery.foodly.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository <OrderItem, Long> {
    List<OrderItem> findOrderById(Long orderId);

}
