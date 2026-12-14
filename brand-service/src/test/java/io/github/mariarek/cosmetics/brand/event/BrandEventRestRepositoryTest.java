package io.github.mariarek.cosmetics.brand.event;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withException;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withNoContent;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;

class BrandEventRestRepositoryTest {

    private static final UUID ID = UUID.fromString("5c8e4e1f-1b6a-4f7e-9a51-2a6f1c0d3b11");
    private static final String BRAND_URL = "http://cosmetic-service/api/brands/" + ID;

    private MockRestServiceServer server;
    private BrandEventRestRepository repository;

    @BeforeEach
    void setUp() {
        RestTemplate restTemplate = new RestTemplateBuilder().rootUri("http://cosmetic-service").build();
        server = MockRestServiceServer.bindTo(restTemplate).build();
        repository = new BrandEventRestRepository(restTemplate);
    }

    @Test
    void brandCreatedSendsBrandName() {
        server.expect(requestTo(BRAND_URL))
                .andExpect(method(HttpMethod.PUT))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().json("""
                        {"name": "Dior"}
                        """))
                .andRespond(withNoContent());

        repository.brandCreated(ID, "Dior");

        server.verify();
    }

    @Test
    void brandDeletedIgnoresBrandUnknownToCosmeticService() {
        server.expect(requestTo(BRAND_URL))
                .andExpect(method(HttpMethod.DELETE))
                .andRespond(withStatus(HttpStatus.NOT_FOUND));

        assertThatCode(() -> repository.brandDeleted(ID)).doesNotThrowAnyException();
        server.verify();
    }

    @Test
    void unreachableCosmeticServiceGivesServiceUnavailable() {
        server.expect(requestTo(BRAND_URL))
                .andRespond(withException(new IOException("connection refused")));

        assertThatThrownBy(() -> repository.brandCreated(ID, "Dior"))
                .isInstanceOfSatisfying(ResponseStatusException.class,
                        e -> assertThat(e.getStatusCode()).isEqualTo(HttpStatus.SERVICE_UNAVAILABLE));
    }
}
