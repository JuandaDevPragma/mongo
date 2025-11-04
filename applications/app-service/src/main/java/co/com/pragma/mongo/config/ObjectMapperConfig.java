package co.com.pragma.mongo.config;

import org.reactivecommons.utils.ObjectMapper;
import org.reactivecommons.utils.ObjectMapperImp;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration for the shared {@link ObjectMapper} used across layers
 * to map between domain and data objects.
 */
@Configuration
public class ObjectMapperConfig {

    /**
     * Provides a singleton {@link ObjectMapper} bean.
     * @return mapper implementation
     */
    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapperImp();
    }

}
