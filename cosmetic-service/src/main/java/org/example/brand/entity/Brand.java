package org.example.brand.entity;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;
import org.example.cosmetic.entity.Cosmetic;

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

    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @OneToMany(mappedBy = "brand", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Cosmetic> cosmetics = new ArrayList<>();

    public void addCosmetic(Cosmetic cosmetic){
        this.cosmetics.add(cosmetic);
        cosmetic.setBrand(this);
    }

    @Override
    public int compareTo(Brand brand) {
        return this.getName().compareTo(brand.getName());
    }
}
