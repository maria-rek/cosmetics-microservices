package org.example.entities;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@ToString
@Builder
@EqualsAndHashCode

public class CosmeticDTO implements Comparable<CosmeticDTO>, Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String name;
    private double price;
    private int volume;
    private String brand;

    @Override
    public int compareTo(CosmeticDTO cosmeticDTO) {
        int nameCompare = this.getName().compareTo(cosmeticDTO.getName());

        if(nameCompare != 0) return nameCompare;

        int priceCompare = Double.compare(this.getPrice(), cosmeticDTO.getPrice());

        if(priceCompare != 0) return priceCompare;

        int volumeCompare = Integer.compare(this.getVolume(), cosmeticDTO.getVolume());

        if(volumeCompare != 0) return volumeCompare;

        return this.getBrand().compareTo(cosmeticDTO.getBrand());
    }
}
