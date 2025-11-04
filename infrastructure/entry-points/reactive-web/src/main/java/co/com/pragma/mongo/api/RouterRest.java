package co.com.pragma.mongo.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

/**
 * Functional router configuration for the Users API.
 * <p>
 * Exposes routes that delegate to {@link Handler} methods.
 */
@Configuration
public class RouterRest {
    /**
     * Defines the HTTP routes and their handlers.
     * <ul>
     *   <li>POST /api/users/save</li>
     *   <li>GET /api/users/get/{id}</li>
     *   <li>GET /api/users/delete/{id}</li>
     * </ul>
     * @param handler reactive handler bean
     * @return a {@link RouterFunction} that maps requests to handler methods
     */
    @Bean
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route(POST("/api/users/save"), handler::listenPostUseCase)
                .andRoute(GET("/api/users/get/{id}"), handler::listenGETUseCase)
                .and(route(GET("/api/users/delete/{id}"), handler::listenDeleteUseCase));
    }
}
