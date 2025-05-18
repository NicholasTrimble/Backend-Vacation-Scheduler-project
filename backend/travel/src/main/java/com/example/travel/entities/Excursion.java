package com.example.travel.entities;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "excursion")
public class Excursion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "excursion_title")
    private String title;

    @Column(name = "excursion_price")
    private BigDecimal price;

    @ManyToOne
    @JoinColumn(name = "vacation_id")
    private Vacation vacation;

    // No need for explicit constructor if using @AllArgsConstructor
}