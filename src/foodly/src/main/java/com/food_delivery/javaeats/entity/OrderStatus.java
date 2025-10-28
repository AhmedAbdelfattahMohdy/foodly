package com.food_delivery.javaeats.entity;

import lombok.*;
import Jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "order_status")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderStatus {

    @Id
    @Column(name = "order_status_id")
    private Long id;

    @Column(name = "order_status_name", nullable = false)
    private String name;

    @Column(name = "order_status_description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "updated_by")
    private Long updatedBy;
}