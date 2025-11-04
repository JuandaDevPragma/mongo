package co.com.pragma.mongo.mongo;

import co.com.pragma.mongo.mongo.model.UserEntity;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;

/**
 * Reactive Spring Data repository for {@link UserEntity} documents.
 */
public interface MongoDBRepository extends ReactiveMongoRepository<UserEntity, String>, ReactiveQueryByExampleExecutor<UserEntity> {
}
