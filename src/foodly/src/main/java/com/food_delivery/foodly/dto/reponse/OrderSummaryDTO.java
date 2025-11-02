package com.food_delivery.foodly.dto.reponse;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderSummaryDTO {
    private Long orderId;
    private Long customerId;
    private String customerName;
    private BigDecimal orderTotalAmount;
    private String status;
    private String deliveryAddress;
    private String paymentMethod;
    private OffsetDateTime estimatedDeliveryTime;
    private String specialInstructions;
    private String customerPhone;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
