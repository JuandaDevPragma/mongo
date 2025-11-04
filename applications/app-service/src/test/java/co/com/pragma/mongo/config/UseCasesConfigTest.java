package co.com.pragma.mongo.config;

import co.com.pragma.mongo.model.UserDomain;
import co.com.pragma.mongo.model.gateway.UserRepositoryGateway;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import reactor.core.publisher.Mono;

import static org.junit.jupiter.api.Assertions.assertTrue;

class UseCasesConfigTest {

    @Test
    void testUseCaseBeansExist() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(TestConfig.class)) {
            String[] beanNames = context.getBeanDefinitionNames();

            boolean useCaseBeanFound = false;
            for (String beanName : beanNames) {
                if (beanName.endsWith("UseCase")) {
                    useCaseBeanFound = true;
                    break;
                }
            }

            assertTrue(useCaseBeanFound, "No beans ending with 'Use Case' were found");
        }
    }

    @Configuration
    @Import(UseCasesConfig.class)
    static class TestConfig {

        @Bean
        public MyUseCase myUseCase() {
            return new MyUseCase();
        }

        @Bean
        public MockGateway mockGateway() {
            return new MockGateway();
        }
    }

    static class MyUseCase {
        public String execute() {
            return "MyUseCase Test";
        }
    }

    static class MockGateway implements UserRepositoryGateway {
        @Override
        public Mono<UserDomain> findById(String id) {
            return null;
        }

        @Override
        public Mono<UserDomain> save(UserDomain user) {
            return null;
        }

        @Override
        public Mono<Void> deleteById(String id) {
            return null;
        }
    }
}