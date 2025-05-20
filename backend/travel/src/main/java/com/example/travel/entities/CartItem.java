package com.example.travel.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@Table(name = "cart_items")
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_item_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cart_id")
    private Cart cart;

    @ManyToOne
    @JoinColumn(name = "vacation_id")
    private Vacation vacation;

    @ManyToMany
    @JoinTable(
            name = "excursion_cartitem",
            joinColumns = @JoinColumn(name = "cart_item_id"),
            inverseJoinColumns = @JoinColumn(name = "excursion_id")
    )
    private Set<Excursion> excursions = new HashSet<>();

    // Helper method to add excursion
    public void addExcursion(Excursion excursion) {
        if (excursion != null) {
            excursions.add(excursion);
            excursion.getCartItems().add(this);
        }
    }

    // Helper method to remove excursion
    public void removeExcursion(Excursion excursion) {
        if (excursion != null) {
            excursions.remove(excursion);
            excursion.getCartItems().remove(this);
        }
    }
}