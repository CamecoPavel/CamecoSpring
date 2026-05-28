package com.example.rentalservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private double pricePerDay;

    @Transient
    private Long categoryId;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}