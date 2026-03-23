package com.amarnath.foodDelivery.foodDelivery.entity;

import com.amarnath.foodDelivery.foodDelivery.common.enums.DeliveryStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "delivery_agents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class DeliveryAgent extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_status")
    @Builder.Default
    DeliveryStatus deliveryStatus = DeliveryStatus.UNASSIGNED;

    @Column(name = "is_available")
    @Builder.Default
    Boolean isAvailable = true;

    @Column(name = "avg_rating")
    @Builder.Default
    Double avgRating = 0.0;

    @Column(name = "vehicle_number")
    String vehicleNumber;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    User user;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    Order order;
}

