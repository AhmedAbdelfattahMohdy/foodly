package com.food_delivery.foodly.resolver;

import com.food_delivery.foodly.entity.User;
import com.food_delivery.foodly.enums.Role;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class MockCurrentUserResolver implements CurrentUserResolver {

    @Autowired
    private HttpServletRequest request;

    @Override
    public User getCurrentUser() {
        String userIdHeader = request.getHeader("X-Mock-User-Id");
        String userRoleHeader = request.getHeader("X-Mock-Role");

        if (userIdHeader == null || userRoleHeader == null) {
            throw new IllegalStateException("Missing X-Mock-User-Id or X-Mock-Role headers for dev profile");
        }

        User currentUser = new User();
        currentUser.setId(Long.parseLong(userIdHeader));
        currentUser.setRole(Role.valueOf(userRoleHeader));
        return currentUser;
    }
}
