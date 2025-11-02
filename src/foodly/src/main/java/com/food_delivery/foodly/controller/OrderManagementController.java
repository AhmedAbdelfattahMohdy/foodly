package com.food_delivery.foodly.controller;


import com.food_delivery.foodly.dto.reponse.OrderItemDTO;
import com.food_delivery.foodly.dto.reponse.OrderSummaryDTO;
import com.food_delivery.foodly.entity.Order;
import com.food_delivery.foodly.entity.OrderItem;
import com.food_delivery.foodly.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/order")
public class OrderManagementController {

    private final OrderService orderService;


    @GetMapping("/summary/{orderId}")
    public ResponseEntity<OrderSummaryDTO> getOrderSummary(@PathVariable("orderId") Long orderId) {
        Order orderSummary = orderService.getOrderSummary(orderId);
        OrderSummaryDTO orderSummaryDTO = buildOrderSummaryDTO(orderSummary);
        log.info("Found order summary for order {}", orderId);
        return ResponseEntity.ok(orderSummaryDTO);
    }


    @GetMapping("/items/{orderId}")
    public ResponseEntity<List<OrderItemDTO>> getOrderItems(@PathVariable("orderId") Long orderId) {
        List<OrderItem> orderItems = orderService.getOrderItems(orderId);
        if (orderItems.isEmpty()) {
            log.warn("No order items found for order ID: {}", orderId);
            return ResponseEntity.ok(Collections.emptyList());

        }
        List<OrderItemDTO> orderItemDTO = buildOrderItemDTOList(orderItems);
        return ResponseEntity.ok(orderItemDTO);
    }

    private static List<OrderItemDTO> buildOrderItemDTOList(List<OrderItem> orderItems) {
        List<OrderItemDTO> orderItemDTOs = orderItems.stream()
                .map(item -> OrderItemDTO.builder()
                        .orderItemId(item.getId())
                        .menuItemId(item.getMenuItemId())
                        .itemName(item.getItemName())
                        .quantity(item.getQuantity())
                        .unitPrice(item.getUnitPrice())
                        .totalPrice(item.getTotalPrice())
                        .build())
                .collect(Collectors.toList());
        return orderItemDTOs;
    }


    private static OrderSummaryDTO buildOrderSummaryDTO(Order order) {
        var customerName = order.getCustomer().getCustomerName();
        var status = order.getOrderStatus() != null ? order.getOrderStatus().getName() : null;

        return OrderSummaryDTO.builder()
                .orderId(order.getId())
                .customerId(order.getCustomer().getCustomerId())
                .customerName(customerName)
                .orderTotalAmount(order.getOrderTotalAmount())
                .status(status)
                .deliveryAddress(order.getDeliveryAddress())
                .paymentMethod(order.getPaymentMethodSnapshot())
                .estimatedDeliveryTime(order.getEstimatedDeliveryTime())
                .specialInstructions(order.getSpecialInstructions())
                .customerPhone(order.getCustomerPhone())
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .build();
    }

}
