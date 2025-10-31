package com.food_delivery.foodly.config;
import com.food_delivery.foodly.entity.Cart;
import com.food_delivery.foodly.entity.CartItem;
import com.food_delivery.foodly.enums.CartStatus;
import com.food_delivery.foodly.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final CartRepository cartRepository;

    @Bean
    public CommandLineRunner loadSampleData() {
        return args -> {
            if (cartRepository.count() == 0) {

                Cart cart1 = Cart.builder()
                        .customerId(1L)
                        .restaurantId(101L)
                        .status(CartStatus.ACTIVE)
                        .build();

                CartItem item1 = CartItem.builder()
                        .cart(cart1)
                        .menuItemId(1001L)
                        .cartItemQuantity(2)
                        .cartItemUnitPrice(BigDecimal.valueOf(50.0))
                        .cartItemSpecialInstructions("Extra spicy")
                        .build();

                CartItem item2 = CartItem.builder()
                        .cart(cart1)
                        .menuItemId(1002L)
                        .cartItemQuantity(1)
                        .cartItemUnitPrice(BigDecimal.valueOf(80.0))
                        .build();

                cart1.setItems(List.of(item1, item2));

                // --- Second Cart ---
                Cart cart2 = Cart.builder()
                        .customerId(2L)
                        .restaurantId(102L)
                        .status(CartStatus.ACTIVE)
                        .build();

                CartItem item3 = CartItem.builder()
                        .cart(cart2)
                        .menuItemId(2001L)
                        .cartItemQuantity(3)
                        .cartItemUnitPrice(BigDecimal.valueOf(30.0))
                        .build();

                cart2.setItems(List.of(item3));


                cartRepository.saveAll(List.of(cart1, cart2));

                System.out.println("✅ Sample carts and items inserted successfully!");
            } else {
                System.out.println("ℹ️ Database already initialized, skipping sample data.");
            }
        };
    }
}