package com.food_delivery.foodly.util;

import com.food_delivery.foodly.service.OrderHandler;
import lombok.extern.slf4j.Slf4j;
@Slf4j
public class OrderChainBuilder {

    private OrderChainBuilder()
    {
    }

    public static OrderHandler build(OrderHandler first, OrderHandler... chain) {
        if (first == null)
        {
            throw new IllegalArgumentException("First handler cannot be null");
        }

        log.info("Initializing order handler chain...");

        OrderHandler current = first;
        for (OrderHandler next : chain)
        {
            if (next == null) {
                log.warn("Encountered null handler; skipping...");
                continue;
            }
            current.setNext(next);
            current = next;
        }

        log.info("Order handler chain built successfully.");
        return first;
    }
}