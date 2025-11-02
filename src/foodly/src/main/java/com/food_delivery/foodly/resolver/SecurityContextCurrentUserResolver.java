package com.food_delivery.foodly.resolver;

import com.food_delivery.foodly.entity.User;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Profile("!dev")
public class SecurityContextCurrentUserResolver implements CurrentUserResolver {

    @Override
    public Optional<User> getCurrentUser() {
        // TODO: Replace this with actual logic to get the user from the Spring Security Context
        // Example:
        // Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        // if (authentication == null || !authentication.isAuthenticated()) {
        //     return null; // or throw an exception
        // }
        // return ((YourUserDetailsClass) authentication.getPrincipal()).getUser();

        throw new UnsupportedOperationException("SecurityContextCurrentUserResolver is not yet implemented. Activate the 'dev' profile to use the mock resolver.");
    }
}
