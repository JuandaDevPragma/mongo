package co.com.pragma.mongo.mongo.config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.ReadConcern;
import com.mongodb.ReadPreference;
import com.mongodb.WriteConcern;
import com.mongodb.reactivestreams.client.MongoClient;
import com.mongodb.reactivestreams.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MongoDB reactive client configuration.
 * <p>
 * Applies CP (Consistency and Partition tolerance) focused settings via
 * majority read/write concerns and primaryPreferred reads.
 */
@Configuration
public class MongoConfig {

    /**
     * Builds a reactive {@link MongoClient} using the provided connection string.
     * @param uri the connection URI
     * @return configured reactive MongoDB client
     */
    @Bean
    public MongoClient mongoClient(@Value("${spring.data.mongodb.uri}") String uri) {
        ConnectionString connection = new ConnectionString(uri);

        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(connection)
                .writeConcern(WriteConcern.MAJORITY.withJournal(true))
                .readConcern(ReadConcern.MAJORITY)
                .readPreference(ReadPreference.primaryPreferred())
                .build();

        return MongoClients.create(settings);
    }
}
