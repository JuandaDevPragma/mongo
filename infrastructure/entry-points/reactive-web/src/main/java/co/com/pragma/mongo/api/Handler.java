package co.com.pragma.mongo.api;

import co.com.pragma.mongo.api.model.UserRequest;
import co.com.pragma.mongo.model.UserDomain;
import co.com.pragma.mongo.usecase.UsersUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

/**
 * Reactive request handler for the Users API.
 * <p>
 * Translates HTTP requests into calls to the application use cases
 * and returns reactive responses.
 */
@Component
@RequiredArgsConstructor
public class Handler {

    private final UsersUseCase useCase;

    /**
     * Handles user creation using the POST endpoint.
     * @param serverRequest incoming request containing a {@link UserRequest} body
     * @return {@link Mono} emitting the HTTP response with the persisted {@link UserDomain}
     */
    public Mono<ServerResponse> listenPostUseCase(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(UserRequest.class)
                .map(u -> UserDomain.builder().age(u.getAge()).name(u.getName()).email(u.getEmail()).lastName(u.getLastName()).build())
                .flatMap(useCase::addUser)
                .flatMap(user -> ServerResponse.ok().bodyValue(user));
    }

    /**
     * Handles user retrieval using the GET endpoint.
     * @param serverRequest incoming request with the path variable {@code id}
     * @return {@link Mono} emitting the HTTP response with the found {@link UserDomain}
     */
    public Mono<ServerResponse> listenGETUseCase(ServerRequest serverRequest) {
        return useCase.getUser(serverRequest.pathVariable("id"))
                .flatMap(user -> ServerResponse.ok().bodyValue(user));
    }

    /**
     * Handles user deletion using the GET endpoint (idempotent delete by id).
     * @param serverRequest incoming request with the path variable {@code id}
     * @return {@link Mono} emitting an OK response when deletion completes
     */
    public Mono<ServerResponse> listenDeleteUseCase(ServerRequest serverRequest) {
        return useCase.deleteUser(serverRequest.pathVariable("id"))
                .then(ServerResponse.ok().build());
    }
}
