package io.github.mariarek.cosmetics.brand.event;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
import java.util.UUID;

@Repository
public class BrandEventRestRepository {

    private final RestTemplate restTemplate;

    public BrandEventRestRepository(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void brandCreated(UUID id, String name) {
        try {
            restTemplate.put("/api/brands/{id}", Map.of("name", name), id);
        } catch (ResourceAccessException | IllegalStateException e) {
            // IllegalStateException means the load balancer found no running cosmetic-service instance.
            throw cosmeticServiceUnavailable();
        }
    }

    public void brandDeleted(UUID id) {
        try {
            restTemplate.delete("/api/brands/{id}", id);
        } catch (HttpClientErrorException.NotFound ignored) {
            // cosmetic-service does not know this brand, so there is nothing to remove there.
        } catch (ResourceAccessException | IllegalStateException e) {
            throw cosmeticServiceUnavailable();
        }
    }

    private static ResponseStatusException cosmeticServiceUnavailable() {
        return new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Cosmetic service unavailable");
    }
}
