package com.example.demo.entities;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "product")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "resource ID",nullable = false,  length = 500)
    private UUID resource;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "price", precision = 38, scale = 2, nullable = false)
    private BigDecimal price;

}
