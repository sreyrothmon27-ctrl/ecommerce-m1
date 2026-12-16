package edu.kh.istad.Ecomerce.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.PageImpl;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name="m1-orders")
public class Order {
    @Id
    private UUID id;

    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @Column(nullable = false)
    private Float discount;

    @Column(nullable = false)
    private BigDecimal grandTotalPrice;

    @Column(nullable = false, length = 50)
    private String orderAddress;

    @Column(nullable = false)
    private Instant orderedAt;

    private Instant updatedAt;

    @ManyToOne
    private Customer customer;

    @OneToMany(mappedBy = "order")
    private List<OrderLine> orderLines;
}