package co.com.pragma.mongo.mongo;

import co.com.pragma.mongo.model.UserDomain;
import co.com.pragma.mongo.model.gateway.UserRepositoryGateway;
import co.com.pragma.mongo.mongo.helper.AdapterOperations;
import co.com.pragma.mongo.mongo.model.UserEntity;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

/**
 * Mongo repository adapter that implements the domain {@link UserRepositoryGateway}
 * using Spring Data Reactive MongoDB repositories.
 */
@Repository
public class MongoRepositoryAdapter extends AdapterOperations<UserDomain, UserEntity, String, MongoDBRepository> implements UserRepositoryGateway {

    /**
     * Creates a new adapter instance.
     * @param repository reactive Spring Data repository for {@link UserEntity}
     * @param mapper object mapper used to convert between domain and data models
     */
    public MongoRepositoryAdapter(MongoDBRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, UserDomain.class));
    }
}
