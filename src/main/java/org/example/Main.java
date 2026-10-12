package org.example;

import org.example.entities.Brand;
import org.example.entities.Cosmetic;
import org.example.entities.CosmeticDTO;

import java.io.*;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ForkJoinPool;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        //Task 2
        System.out.println("Task 2");
        List<Brand> brands = Data.create();
        printBrands(brands);

        //Task 3
        System.out.println("\nTask 3");
        Set<Cosmetic> cosmetics = brands.stream().flatMap( brand -> {
            return brand.getCosmetics().stream();
        }).collect(Collectors.toSet());

        cosmetics.stream().forEach(cosmetic -> {
            System.out.println(cosmetic);
        });

        //Task 4
        System.out.println("\nTask 4");
        cosmetics.stream()
                .filter(cosmetic -> cosmetic.getPrice() > 100)
                .sorted((c1,c2)->Double.compare(c1.getPrice(),c2.getPrice()))
                .forEach(cosmetic -> {
                    System.out.println(cosmetic);
                });

        //Task 5
        System.out.println("\nTask 5");
        List<CosmeticDTO> cosmeticsDTO = cosmetics.stream().map(cosmetic -> CosmeticDTO.builder()
                .name(cosmetic.getName())
                .price(cosmetic.getPrice())
                .volume(cosmetic.getVolume())
                .brand(cosmetic.getBrand().getName()).build())
                .sorted().toList();

        cosmeticsDTO.stream().forEach(cosmeticDTO -> {
            System.out.println(cosmeticDTO);
        });

        //Task 6
        System.out.println("\nTask 6");
        saveBrands(brands);
        loadAndPrintBrands();

        //Task 7
        System.out.println("\nTask 7");
        for(int i = 1; i < 5; i++) {

            System.out.println(i+" threads");
            try(ForkJoinPool pool = new ForkJoinPool(i);){
                pool.submit(() -> {
                    brands.parallelStream().forEach(brand -> {
                        System.out.println(Thread.currentThread().getName()+"  "+brand);
                        brand.getCosmetics().stream().forEach(cosmetic -> {
                            System.out.println(Thread.currentThread().getName()+"  "+cosmetic);
                            try{
                                Thread.sleep(1000);
                            }catch (InterruptedException e){
                                Thread.currentThread().interrupt();
                                System.out.println(e);
                            }
                        });
                    });
                }).get();
            } catch (Exception e){
                System.out.println(e);
            }
            System.out.println();
        }

    }

    private static void printBrands(List<Brand> brands) {
        brands.forEach(brand -> {
            System.out.println(brand);
            brand.getCosmetics().forEach(cosmetic -> {
                System.out.println("\t • " + cosmetic);
            });
        });
    }

    private static void saveBrands(List<Brand> brands) {
        try (FileOutputStream fos = new FileOutputStream("brands.bin");
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(brands);

        } catch (IOException e) {
            System.out.println(e);
        }
    }

    private static void loadAndPrintBrands() {
        try (FileInputStream fis = new FileInputStream("brands.bin");
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            List<Brand> brandList = (List<Brand>) ois.readObject();

            printBrands(brandList);

        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e);
        }
    }

}