package com.amarnath.foodDelivery.foodDelivery.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Getter @Setter
@Table(name = "addresses")
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "street", nullable = false)
    String street;

    @Column(name = "city", nullable = false)
    String city;

    @Column(name = "state", nullable = false)
    String state;

    @Column(name = "pin_code", nullable = false)
    String pinCode;

    @Column(name = "is_default", nullable = false)
    boolean isDefault;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    User user;
}

