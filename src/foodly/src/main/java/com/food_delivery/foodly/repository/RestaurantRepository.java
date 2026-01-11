package com.food_delivery.foodly.repository;

import com.food_delivery.foodly.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
}
