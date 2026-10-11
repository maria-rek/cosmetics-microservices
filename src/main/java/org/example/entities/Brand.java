package org.example.entities;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import lombok.*;

@Getter
@Setter
@ToString
@Builder
@EqualsAndHashCode

public class Brand implements Comparable<Brand>, Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String name;
    private int foundedYear;
    private String country;

    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Cosmetic> cosmetics = new ArrayList<>();

    public void addCosmetic(Cosmetic cosmetic){
        this.cosmetics.add(cosmetic);
        cosmetic.setBrand(this);
    }

    @Override
    public int compareTo(Brand brand) {
        int nameCompare = this.getName().compareTo(brand.getName());

        if(nameCompare != 0) return nameCompare;

        int yearCompare = Integer.compare(this.getFoundedYear(), brand.getFoundedYear());

        if(yearCompare != 0) return yearCompare;

        return this.getCountry().compareTo(brand.getCountry());
    }
}
