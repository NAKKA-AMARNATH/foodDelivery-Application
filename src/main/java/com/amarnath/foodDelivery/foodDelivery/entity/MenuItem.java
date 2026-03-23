package com.amarnath.foodDelivery.foodDelivery.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Builder
@Table(name = "menu_items")
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MenuItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "name", nullable = false)
    String name;

    @Column(name = "description")
    String description;

    @Column(name = "price", nullable = false,
            precision = 10, scale = 2)
    BigDecimal price;

    @Column(name = "category")
    String category;

    @Column(name = "is_vegetarian")
    @Builder.Default
    Boolean isVegetarian = false;

    @Column(name = "is_available")
    @Builder.Default
    Boolean isAvailable = true;

    @Column(name = "image_url")
    String imageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    Restaurant restaurant;

}

