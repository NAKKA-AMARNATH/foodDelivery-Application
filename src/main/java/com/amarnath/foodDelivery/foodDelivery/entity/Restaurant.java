package com.amarnath.foodDelivery.foodDelivery.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Getter@Setter
@Entity
@Builder
@Table(name = "restaurants")
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Restaurant extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "name", nullable = false)
    String name;

    @Column(name = "description", nullable = false)
    String description;

    @Column(name = "phone", nullable = false)
    String phone;

    @Column(name = "email", nullable = false)
    String email;

    @Column(name = "address", nullable = false)
    String address;

    @Column(name = "city", nullable = false)
    String city;

    @Column(name = "pincode" , nullable = false)
    String pincode;

    @Column(name = "cuisine_type")
    String cuisineType;

    @Column(name = "avg_delivery_time")
    Integer avgDeliveryTime;

    @Column(name = "avg_rating")
    @Builder.Default
    Double avgRating = 0.0;

    @Column(name = "is_open")
    @Builder.Default
    Boolean isOpen = true;

    @Column(name = "is_active")
    @Builder.Default
    Boolean isActive = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    User owner;

    @OneToMany(
            mappedBy = "restaurant",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    @Builder.Default
    List<MenuItem> menuItems = new ArrayList<>();


}

