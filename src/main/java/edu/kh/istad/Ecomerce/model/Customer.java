package edu.kh.istad.Ecomerce.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name="m1_customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false, length = 60)
    private String email;
    @Column(unique = true, nullable = false, length = 12)
    private String phoneNumber;
    @Column(nullable = false)
    private Boolean isDeleted;


    @OneToOne
    private User user;

    @OneToMany(mappedBy = "customer")
    private List<Order> orders;


}
