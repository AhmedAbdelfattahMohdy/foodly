package com.food_delivery.foodly.resolver;

import com.food_delivery.foodly.entity.User;
import com.food_delivery.foodly.enums.Role;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Profile("dev")
public class MockCurrentUserResolver implements CurrentUserResolver {

    @Autowired
    private HttpServletRequest request;

    @Override
    public Optional<User> getCurrentUser() {
        String userIdHeader = request.getHeader("X-User-Id");
        String userRoleHeader = request.getHeader("X-User-Role");

        if (userIdHeader == null || userRoleHeader == null) {
           return Optional.empty();
        }

        User currentUser = new User();
        currentUser.setId(Long.parseLong(userIdHeader));
        currentUser.setRole(Role.valueOf(userRoleHeader));

        return Optional.of(currentUser);
    }
}
