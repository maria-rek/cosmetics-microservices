package org.example.brand.event;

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
            // IllegalStateException: load balancer nie znalazł żadnej działającej instancji cosmetic-service
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Cosmetic service unavailable");
        }
    }

    public void brandDeleted(UUID id) {
        try {
            restTemplate.delete("/api/brands/{id}", id);
        } catch (HttpClientErrorException.NotFound e) {
            // marki i tak nie ma w cosmetic-service, więc nie ma czego usuwać
        } catch (ResourceAccessException | IllegalStateException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Cosmetic service unavailable");
        }
    }
}
