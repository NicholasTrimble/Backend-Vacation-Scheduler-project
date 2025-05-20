package com.example.travel.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@Table(name = "vacations")
public class Vacation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vacation_id")
    private Long id;

    @Column(name = "vacation_title")
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "travel_fare_price")
    private BigDecimal price;

    @Column(name = "image_url")
    private String imageUrl;

    @OneToMany(mappedBy = "vacation", cascade = CascadeType.ALL)
    private Set<Excursion> excursions = new HashSet<>();

    // Helper method to add excursion
    public void addExcursion(Excursion excursion) {
        if (excursion != null) {
            excursions.add(excursion);
            excursion.setVacation(this);
        }
    }

    // Helper method to remove excursion
    public void removeExcursion(Excursion excursion) {
        if (excursion != null) {
            excursions.remove(excursion);
            excursion.setVacation(null);
        }
    }
}