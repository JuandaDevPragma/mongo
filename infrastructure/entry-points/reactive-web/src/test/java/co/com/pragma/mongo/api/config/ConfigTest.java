package co.com.pragma.mongo.api.config;

import co.com.pragma.mongo.api.Handler;
import co.com.pragma.mongo.api.RouterRest;
import co.com.pragma.mongo.model.UserDomain;
import co.com.pragma.mongo.usecase.UsersUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ContextConfiguration(classes = {ConfigTest.TestConfig.class})
@WebFluxTest
class ConfigTest {

    @Autowired
    private WebTestClient webTestClient;

    @Autowired
    private UsersUseCase usersUseCase;

    @Test
    void corsConfigurationShouldAllowOrigins() {

        when(usersUseCase.addUser(any(UserDomain.class)))
                .thenReturn(Mono.just(UserDomain.builder().build()));

        webTestClient.post()
                .uri("/api/users/save")
                .exchange()
                .expectStatus().isOk()
                .expectHeader().valueEquals("Content-Security-Policy",
                        "default-src 'self'; frame-ancestors 'self'; form-action 'self'")
                .expectHeader().valueEquals("Strict-Transport-Security", "max-age=31536000;")
                .expectHeader().valueEquals("X-Content-Type-Options", "nosniff")
                .expectHeader().valueEquals("Server", "")
                .expectHeader().valueEquals("Cache-Control", "no-store")
                .expectHeader().valueEquals("Pragma", "no-cache")
                .expectHeader().valueEquals("Referrer-Policy", "strict-origin-when-cross-origin");
    }


    @Configuration
    @Import({RouterRest.class, Handler.class, CorsConfig.class, SecurityHeadersConfig.class})
    static class TestConfig {

        @Bean
        public UsersUseCase usersUseCase() {
            return mock(UsersUseCase.class);
        }
    }

}