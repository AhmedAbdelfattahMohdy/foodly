package com.food_delivery.foodly.dto.response;

import lombok.*;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderHistoryPageDTO {

    private int page;
    private int size;
    private long totalElements;
    private int totalPages;
    private List<OrderHistoryItemDTO> orders;
}
