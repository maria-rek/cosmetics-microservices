package org.example;

import org.example.brand.entity.Brand;
import org.example.brand.service.BrandService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
@ConditionalOnProperty(name = "commandline.enabled", havingValue = "true", matchIfMissing = true)
public class CommandLine implements CommandLineRunner {

    private final BrandService brandService;

    public CommandLine(BrandService brandService) {
        this.brandService = brandService;
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String input;
        main_loop:
        while (true) {
            System.out.println("\nCommands:");
            System.out.println("1) get_Brands");
            System.out.println("2) exit\n");

            input = scanner.nextLine();

            switch (input) {
                case "1" ->{
                    for(Brand brand : brandService.findAll()) {
                        System.out.println(brand);
                    }
                }

                case "2" ->{
                    break main_loop;
                }

                default -> {
                    System.out.println("Invalid input");
                }
            }
        }
    }

}
