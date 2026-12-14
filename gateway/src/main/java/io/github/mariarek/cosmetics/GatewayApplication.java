package io.github.mariarek.cosmetics;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }

    @Bean
    public RouteLocator customRouteLocator(
            RouteLocatorBuilder builder,
            @Value("${brands.url}") String brandsUrl,
            @Value("${cosmetics.url}") String cosmeticsUrl) {
        return builder
                .routes()
                .route("brand-service", r -> r
                        .path("/api/brands", "/api/brands/*")
                        .uri(brandsUrl))
                .route("cosmetic-service", r -> r
                        .path("/api/cosmetics", "/api/cosmetics/*",
                                "/api/brands/*/cosmetics", "/api/brands/*/cosmetics/*")
                        .uri(cosmeticsUrl))
                .build();
    }
}
