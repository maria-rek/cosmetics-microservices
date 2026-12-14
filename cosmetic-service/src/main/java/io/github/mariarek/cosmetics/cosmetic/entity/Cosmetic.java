package io.github.mariarek.cosmetics.cosmetic.entity;

import io.github.mariarek.cosmetics.brand.entity.Brand;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cosmetics")
public class Cosmetic {

    @Id
    @Builder.Default
    private UUID id = UUID.randomUUID();

    private String name;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    private int volume;

    @ToString.Exclude
    @ManyToOne
    @JoinColumn(name = "brands_id")
    private Brand brand;
}
