package co.com.pragma.mongo.config;

import co.com.pragma.mongo.model.gateway.UserRepositoryGateway;
import co.com.pragma.mongo.usecase.UsersUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

/**
 * Spring configuration to wire application use cases.
 */
@Configuration
@ComponentScan(basePackages = "co.com.pragma.mongo.usecase",
        includeFilters = {
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "^.+UseCase$")
        },
        useDefaultFilters = false)
public class UseCasesConfig {

    /**
     * Provides the {@link UsersUseCase} bean using the domain gateway.
     * @param userRepositoryGateway domain gateway for users
     * @return configured use case instance
     */
    @Bean
    UsersUseCase usersUseCase(UserRepositoryGateway userRepositoryGateway) {
        return new UsersUseCase(userRepositoryGateway);
    }
}
