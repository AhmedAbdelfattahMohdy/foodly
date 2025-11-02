package com.food_delivery.foodly.config;

import com.food_delivery.foodly.service.MenuService;
import com.food_delivery.foodly.service.OrderHandler;
import com.food_delivery.foodly.service.OrderService;
import com.food_delivery.foodly.service.impl.CartServiceImpl;
import com.food_delivery.foodly.service.impl.MenuserviceImpl;
import com.food_delivery.foodly.service.impl.OrderServiceImp;
import com.food_delivery.foodly.util.OrderChainBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class OrderHandlerConfig {
    private final OrderServiceImp orderService;
    private final MenuserviceImpl menuService;
    private final CartServiceImpl cartService;

    @Bean
    public OrderHandler orderHandlerChain() {
        return OrderChainBuilder.build(
                cartService,
                menuService,
                orderService
        );
    }
}
