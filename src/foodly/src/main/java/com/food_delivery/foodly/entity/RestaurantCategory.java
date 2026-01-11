// Java
package com.food_delivery.foodly.entity;

import lombok.*;
import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "restaurant_category")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantCategory {

    @Id
    @Column(name = "restaurant_category_id")
    private Long id;

    @Column(name = "restaurant_category_name", nullable = false, length = 255)
    private String name;

    @Column(name = "restaurant_category_icon_url", length = 500)
    private String iconUrl;

    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "updated_by")
    private Long updatedBy;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Singular
    private List<Restaurant> restaurants = new ArrayList<>();
}
