package com.food_delivery.foodly.dto.response;

import lombok.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderHistoryItemDTO {

    private Long orderId;

    private String restaurantName;

    private String status;

    private BigDecimal totalAmount;

    private OffsetDateTime createdAt;

    private OffsetDateTime estimatedDeliveryTime;

    private Integer itemsCount;
}
