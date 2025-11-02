package com.food_delivery.foodly.repository;

import com.food_delivery.foodly.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

<<<<<<< HEAD
import java.util.List;

@Repository
public interface OrderStatusRepository extends JpaRepository<OrderStatus, Long>
{
=======
import java.util.Optional;

@Repository
public interface OrderStatusRepository extends JpaRepository<OrderStatus, Long> {
    Optional<OrderStatus> findByName(String name);
>>>>>>> bad66fa1fe3a49f7c243293290ca4915d0404f7e
}
