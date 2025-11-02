package com.food_delivery.foodly.repository;

import com.food_delivery.foodly.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    Optional<MenuItem> findByMenuItemName(String menuItemName);

    Optional<MenuItem> findByMenuItemId(Long menuItemId);


}
