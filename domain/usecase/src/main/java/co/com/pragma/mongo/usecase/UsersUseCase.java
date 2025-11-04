package co.com.pragma.mongo.usecase;

import co.com.pragma.mongo.model.UserDomain;
import co.com.pragma.mongo.model.gateway.UserRepositoryGateway;
import reactor.core.publisher.Mono;

/**
 * Application use case that orchestrates user operations using the domain gateway.
 * <p>
 * Keeps domain logic independent of the infrastructure by relying on
 * the {@link UserRepositoryGateway} port.
 */
public class UsersUseCase {

    private final UserRepositoryGateway userRepositoryGateway;

    /**
     * Creates a new instance of the use case.
     * @param userRepositoryGateway domain gateway for user persistence
     */
    public UsersUseCase(UserRepositoryGateway userRepositoryGateway) {
        this.userRepositoryGateway = userRepositoryGateway;
    }

    /**
     * Adds or updates a user in the system.
     * @param user user information to persist
     * @return a {@link Mono} emitting the saved {@link UserDomain}
     */
    public Mono<UserDomain> addUser(UserDomain user) {
        return this.userRepositoryGateway.save(user);
    }

    /**
     * Retrieves a user by its identifier.
     * @param id unique user identifier
     * @return a {@link Mono} emitting the found {@link UserDomain}, or empty if not found
     */
    public Mono<UserDomain> getUser(String id) {
        return this.userRepositoryGateway.findById(id);
    }

    /**
     * Deletes a user by its identifier.
     * @param id unique user identifier
     * @return a {@link Mono} signalling completion when the deletion finishes
     */
    public Mono<Void> deleteUser(String id) {
        return this.userRepositoryGateway.deleteById(id);
    }
}
