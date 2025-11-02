package com.food_delivery.foodly.config;
import com.food_delivery.foodly.entity.Cart;
import com.food_delivery.foodly.entity.CartItem;
import com.food_delivery.foodly.entity.MenuItem;
import com.food_delivery.foodly.enums.CartStatus;
import com.food_delivery.foodly.repository.CartItemRepository;
import com.food_delivery.foodly.repository.CartRepository;
import com.food_delivery.foodly.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final MenuItemRepository menuItemRepository;

    @Bean
    public CommandLineRunner loadSampleData() {
        return args -> {


            MenuItem burger = MenuItem.builder()
                    .menuCategoryId(1L)
                    .menuItemName("Cheese Burger")
                    .menuItemDescription("Juicy beef patty with cheddar cheese")
                    .menuItemImageUrl("https://example.com/burger.jpg")
                    .menuItemPrice(BigDecimal.valueOf(75.00))
                    .menuItemStockQuantity(50)
                    .menuItemIsActive(true)
                    .menuItemDisplayOrder(1)
                    .createdAt(Instant.now())
                    .updatedAt(Instant.now())
                    .createdBy(1L)
                    .updatedBy(1L)
                    .build();

            MenuItem pizza = MenuItem.builder()
                    .menuCategoryId(1L)
                    .menuItemName("Margherita Pizza")
                    .menuItemDescription("Classic pizza with mozzarella and tomato")
                    .menuItemImageUrl("https://example.com/pizza.jpg")
                    .menuItemPrice(BigDecimal.valueOf(120.00))
                    .menuItemStockQuantity(40)
                    .menuItemIsActive(true)
                    .menuItemDisplayOrder(2)
                    .createdAt(Instant.now())
                    .updatedAt(Instant.now())
                    .createdBy(1L)
                    .updatedBy(1L)
                    .build();

            menuItemRepository.saveAll(Arrays.asList(burger, pizza));
            log.info("✅ Menu items inserted.");

            Cart cart = Cart.builder()
                    .customerId(1L)
                    .restaurantId(1L)
                    .status(CartStatus.ACTIVE)
                    .createdBy(1L)
                    .updatedBy(1L)
                    .createdAt(Instant.now())
                    .updatedAt(Instant.now())
                    .build();
            cartRepository.save(cart);
            log.info("✅ Cart inserted with ID: {}", cart.getCartId());

            // --- 3️⃣ Create Cart Items ---



            CartItem item1 = CartItem.builder()
                    .cart(cart)
                    .menuItemId(burger.getMenuItemId())
                    .cartItemQuantity(2)
                    .cartItemUnitPrice(burger.getMenuItemPrice())
                    .cartItemSpecialInstructions("Extra cheese")
                    .cartItemTotalPrice(burger.getMenuItemPrice().multiply(BigDecimal.valueOf(2)))
                    .createdBy(1L)
                    .updatedBy(1L)
                    .createdAt(Instant.now())
                    .updatedAt(Instant.now())
                    .build();

            CartItem item2 = CartItem.builder()
                    .cart(cart)
                    .menuItemId(pizza.getMenuItemId())
                    .cartItemQuantity(1)
                    .cartItemUnitPrice(pizza.getMenuItemPrice())
                    .cartItemSpecialInstructions("No olives")
                    .cartItemTotalPrice(pizza.getMenuItemPrice().multiply(BigDecimal.valueOf(1)))
                    .createdBy(1L)
                    .updatedBy(1L)
                    .createdAt(Instant.now())
                    .updatedAt(Instant.now())
                    .build();

            cartItemRepository.saveAll(Arrays.asList(item1, item2));
            log.info("✅ Cart items inserted.");

        };
    }
}