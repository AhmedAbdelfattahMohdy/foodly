package com.food_delivery.foodly.repository;

import com.food_delivery.foodly.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
