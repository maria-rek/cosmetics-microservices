package org.example.entities;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@ToString
@Builder
@EqualsAndHashCode

public class Cosmetic implements Comparable<Cosmetic>, Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String name;
    private double price;
    private int volume;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Brand brand;

    @Override
    public int compareTo(Cosmetic cosmetic) {
        int nameCompare = this.getName().compareTo(cosmetic.getName());

        if(nameCompare != 0) return nameCompare;

        int priceCompare = Double.compare(this.getPrice(), cosmetic.getPrice());

        if(priceCompare != 0) return priceCompare;

        return Integer.compare(this.getVolume(), cosmetic.getVolume());
    }
}
