package com.anz.customer.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

@Entity
@Table(name = "customer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_number",
            nullable = false,
            unique = true,
            length = 30)
    private String customerNumber;

    @Column(name = "business_name",
            nullable = false,
            length = 150)
    private String businessName;

    @Column(name = "email",
            nullable = false,
            length = 150)
    private String email;

    @Column(name = "phone_number",
            length = 20)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "customer_type",
            nullable = false,
            length = 20)
    private CustomerType customerType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status",
            nullable = false,
            length = 20)
    private CustomerStatus status;

    // Created timestamp – only generated during INSERT
    @Generated(event = {EventType.INSERT})
    @Column(name = "created_at",
            nullable = false,
            insertable = false,
            updatable = false)
    private LocalDateTime createdAt;

    // Updated timestamp – generated during INSERT and UPDATE
    @Generated(event = {EventType.INSERT, EventType.UPDATE})
    @Column(name = "updated_at",
            nullable = false,
            insertable = false,
            updatable = false)
    private LocalDateTime updatedAt;
}
