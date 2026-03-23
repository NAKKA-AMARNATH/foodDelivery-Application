package com.amarnath.foodDelivery.foodDelivery.entity;

import com.amarnath.foodDelivery.foodDelivery.common.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class Order extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    @Builder.Default
    OrderStatus status = OrderStatus.PLACED;

    @Column(name = "total_amount", nullable = false,
    precision = 10, scale = 2)
    BigDecimal totalAmount;

    @Column(name = "delivery_fee",
    precision = 10, scale = 2)
    @Builder.Default
    BigDecimal deliveryFee = BigDecimal.ZERO;

    @Column(name = "delivery_address", nullable = false)
    String deliveryAddress;

    @Column(name = "Special_instructions")
    String specialInstructions;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    User customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    Restaurant restaurant;

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )@Builder.Default
    List<OrderItem> orderItems = new ArrayList<>();

    @OneToOne(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    Payment payment;

    @OneToOne(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    DeliveryAgent deliveryAgent;



}

