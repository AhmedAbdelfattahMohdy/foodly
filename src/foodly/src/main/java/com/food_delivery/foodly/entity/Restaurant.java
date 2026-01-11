// Java
package com.food_delivery.foodly.entity;

import lombok.*;
import jakarta.persistence.*;

import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import com.food_delivery.foodly.enums.RestaurantStatus;

@Entity
@Table(name = "restaurant")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Restaurant {

    @Id
    @Column(name = "restaurant_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_category_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private RestaurantCategory category;

    @Column(name = "restaurant_name", nullable = false, length = 255)
    private String name;

    @Column(name = "restaurant_description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "location", columnDefinition = "geography(Point, 4326)")
    private String location;

    @Column(name = "restaurant_logo_image_url", length = 500)
    private String logoImageUrl;

    @Column(name = "restaurant_cover_image_url", length = 500)
    private String coverImageUrl;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private RestaurantStatus status;

    @Column(name = "restaurant_address", nullable = false, columnDefinition = "TEXT")
    private String address;

    @Column(name = "restaurant_phone", length = 20)
    private String phone;

    @Column(name = "opening_time", nullable = false)
    private LocalTime openingTime;

    @Column(name = "closing_time", nullable = false)
    private LocalTime closingTime;

    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "updated_by")
    private Long updatedBy;

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Singular("menu")
    private List<Menu> menus = new ArrayList<>();

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Singular("order")
    private List<Order> orders = new ArrayList<>();
}

