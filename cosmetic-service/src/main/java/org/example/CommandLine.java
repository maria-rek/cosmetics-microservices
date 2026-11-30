package org.example;

import org.example.brand.entity.Brand;
import org.example.cosmetic.entity.Cosmetic;
import org.example.brand.service.BrandService;
import org.example.cosmetic.service.CosmeticService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
@ConditionalOnProperty(name = "commandline.enabled", havingValue = "true", matchIfMissing = true)
public class CommandLine implements CommandLineRunner {

    private final BrandService brandService;
    private final CosmeticService cosmeticService;

    public CommandLine(BrandService brandService, CosmeticService cosmeticService) {
        this.brandService = brandService;
        this.cosmeticService = cosmeticService;
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String input;
        main_loop:
        while (true) {
            System.out.println("\nCommands:");
            System.out.println("1) get_Brands");
            System.out.println("2) get_Cosmetics");
            System.out.println("3) add_Cosmetic");
            System.out.println("4) remove_Cosmetic");
            System.out.println("5) get_Cosmetics_By_Brand");
            System.out.println("6) exit\n");

            input = scanner.nextLine();

            switch (input) {
                case "1" ->{
                    for(Brand brand : brandService.findAll()) {
                        System.out.println(brand);
                    }
                }

                case "2" ->{
                    for(Cosmetic cosmetic : cosmeticService.findAll()) {
                        System.out.println(cosmetic);
                    }
                }

                case "3" ->{
                    System.out.println("Enter Cosmetic Name");

                    String name = scanner.nextLine();
                    System.out.println("Enter Cosmetic Price");
                    double price = scanner.nextDouble();
                    System.out.println("Enter Cosmetic Volume");
                    int volume = scanner.nextInt();

                    List<Brand> brands = brandService.findAll();
                    for(int i = 0; i < brands.size(); i++) {
                        System.out.println(i+") "+brands.get(i).getName());
                    }
                    System.out.println("Enter Brand Number:");
                    int brandNumber = scanner.nextInt();

                    Cosmetic cosmetic = Cosmetic
                            .builder()
                            .name(name)
                            .price(price)
                            .volume(volume)
                            .brand(brands.get(brandNumber))
                            .build();

                    cosmeticService.addCosmetic(cosmetic);
                    System.out.println("Cosmetic Added");
                }


                case "4" ->{
                    List<Cosmetic> cosmetics = cosmeticService.findAll();
                    for(int i = 0; i < cosmetics.size(); i++) {
                        System.out.println(i+") "+cosmetics.get(i).getName());
                    }
                    System.out.println("Enter Cosmetic Number:");
                    int cosmeticNumber = scanner.nextInt();

                    cosmeticService.deleteCosmetic(cosmetics.get(cosmeticNumber));
                    System.out.println("Cosmetic Deleted");
                }

                case "5" -> {
                     List<Brand> brands = brandService.findAll();

                     for(int i = 0; i < brands.size(); i++) {
                         System.out.println(i+") "+brands.get(i).getName());
                     }
                     System.out.println("Enter Brand Number:");
                     int brandNumber = scanner.nextInt();
                     List<Cosmetic> cosmetics = cosmeticService.findByBrand(brands.get(brandNumber));
                     for(int i = 0; i < cosmetics.size(); i++) {
                         System.out.println("• "+cosmetics.get(i));
                     }
                }

                case "6" ->{
                    break main_loop;
                }

                default -> {
                    System.out.println("Invalid input");
                }
            }
            scanner.nextLine();
        }
    }

}
