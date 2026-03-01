package fip.ecommerce.models;


import fip.ecommerce.enums.OrderStatus;
import fip.ecommerce.enums.PaymentMethod;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@NoArgsConstructor
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
@Table(name="orders")
public class Order {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "user_id")
        private User user;

        @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
        private List<OrderItem> orderItems;

        @Column(nullable = false, precision = 12, scale = 2)
        private BigDecimal totalAmount;

        @Column(nullable = false)
        private String currency;

        @Column(nullable = false)
        @Enumerated(EnumType.STRING)
        private OrderStatus status;

        @Column(nullable = false)
        @Enumerated(EnumType.STRING)
        private PaymentMethod paymentMethod;


        @Embedded
        private Address deliveryAddress;

        @Column(nullable = false)
        @CreatedDate
        private LocalDateTime orderDate;

        private LocalDateTime shippedDate;

        private LocalDateTime firstDeliveryDate;

        private LocalDateTime lastDeliveryDate;
}
