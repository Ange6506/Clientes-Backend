package com.example.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String fullName;

    @Setter
    private String email;

    @Setter
    private String phone;

    @Setter
    private Boolean isActive;

    @Setter
    private LocalDateTime createdAt = LocalDateTime.now();
    @Setter
    @OneToMany(mappedBy = "customer")
    private List<Order> orders;

}