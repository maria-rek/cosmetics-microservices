package io.github.mariarek.cosmetics.brand.entity;

import java.io.Serial;
import java.io.Serializable;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString
@Builder
@EqualsAndHashCode
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "brands")
public class Brand implements Comparable<Brand>, Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @Id
    @Builder.Default
    @ToString.Exclude
    private UUID id = UUID.randomUUID();
    private String name;
    private int foundedYear;
    private String country;

    @Override
    public int compareTo(Brand brand) {
        int nameCompare = this.getName().compareTo(brand.getName());

        if(nameCompare != 0) return nameCompare;

        int yearCompare = Integer.compare(this.getFoundedYear(), brand.getFoundedYear());

        if(yearCompare != 0) return yearCompare;

        return this.getCountry().compareTo(brand.getCountry());
    }
}
