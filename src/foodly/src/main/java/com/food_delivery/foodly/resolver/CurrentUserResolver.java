package com.food_delivery.foodly.resolver;

import com.food_delivery.foodly.entity.User;

import java.util.Optional;

public interface CurrentUserResolver {
    Optional<User> getCurrentUser();
}
