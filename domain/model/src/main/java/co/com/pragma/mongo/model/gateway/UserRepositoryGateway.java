package co.com.pragma.mongo.model.gateway;

import co.com.pragma.mongo.model.UserDomain;
import reactor.core.publisher.Mono;

/**
 * Gateway (port) that defines the operations for persisting and retrieving users.
 * <p>
 * This interface belongs to the domain layer and must not depend on infrastructure
 * details. Adapters implement this contract to communicate with external systems
 * such as databases or APIs.
 */
public interface UserRepositoryGateway {
    /**
     * Retrieves a user by its identifier.
     * @param id unique user identifier
     * @return a {@link Mono} emitting the found {@link UserDomain} or completing empty if not found
     */
    Mono<UserDomain> findById(String id);

    /**
     * Persists a new user or updates an existing one.
     * @param user domain model to save
     * @return a {@link Mono} emitting the saved {@link UserDomain}
     */
    Mono<UserDomain> save(UserDomain user);

    /**
     * Deletes a user by its identifier.
     * @param id unique user identifier
     * @return a {@link Mono} signalling completion when the deletion finishes
     */
    Mono<Void> deleteById(String id);
}
