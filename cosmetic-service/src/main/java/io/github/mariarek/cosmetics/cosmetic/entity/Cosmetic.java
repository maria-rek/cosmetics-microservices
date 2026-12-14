package io.github.mariarek.cosmetics.cosmetic.entity;

import jakarta.persistence.*;
import lombok.*;
import io.github.mariarek.cosmetics.brand.entity.Brand;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@ToString
@Builder
@EqualsAndHashCode
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "cosmetics")
public class Cosmetic implements Comparable<Cosmetic>, Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @Id
    @Builder.Default
    @ToString.Exclude
    private UUID id = UUID.randomUUID();
    private String name;
    @Column(precision = 10, scale = 2)
    private BigDecimal price;
    private int volume;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToOne
    @JoinColumn(name = "brands_id")
    private Brand brand;

    @Override
    public int compareTo(Cosmetic cosmetic) {
        int nameCompare = this.getName().compareTo(cosmetic.getName());

        if(nameCompare != 0) return nameCompare;

        int priceCompare = this.getPrice().compareTo(cosmetic.getPrice());

        if(priceCompare != 0) return priceCompare;

        return Integer.compare(this.getVolume(), cosmetic.getVolume());
    }
}
