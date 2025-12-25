package com.rch.ecommerce.order;


import com.rch.ecommerce.persistence.enums.EOrderStatus;
import com.rch.ecommerce.user.UserEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="order_id")
    private Long id;

    @Column(name="invoice_url")
    private String invoiceUrl;

    @CreationTimestamp
    @Column(name="order_date", updatable = false)
    private LocalDateTime orderDate;

    @Enumerated(EnumType.STRING)
    private EOrderStatus status;

    @Column(nullable = false)
    private Double total;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItemEntity> items;
}
