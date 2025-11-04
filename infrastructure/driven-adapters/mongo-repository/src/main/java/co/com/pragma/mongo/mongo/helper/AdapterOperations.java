package co.com.pragma.mongo.mongo.helper;

import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.lang.reflect.ParameterizedType;
import java.util.function.Function;

import static org.springframework.data.domain.Example.of;

/**
 * Base helper class to implement reactive repository adapters.
 * <p>
 * Provides common CRUD operations and mapping between domain entities (E)
 * and data documents (D) using a shared {@link ObjectMapper} and a Spring Data
 * reactive repository (R).
 *
 * @param <E> domain entity type
 * @param <D> data (persistence) type
 * @param <I> identifier type
 * @param <R> reactive repository type
 */
public abstract class AdapterOperations<E, D, I, R extends ReactiveCrudRepository<D, I> & ReactiveQueryByExampleExecutor<D>> {

    protected R repository;
    protected ObjectMapper mapper;
    private final Class<D> dataClass;
    private final Function<D, E> toEntityFn;

    /**
     * Creates a new adapter operations helper.
     * @param repository reactive repository for data type D
     * @param mapper object mapper for conversions between E and D
     * @param toEntityFn mapping function from data to domain
     */
    @SuppressWarnings("unchecked")
    protected AdapterOperations(R repository, ObjectMapper mapper, Function<D, E> toEntityFn) {
        this.repository = repository;
        this.mapper = mapper;
        ParameterizedType genericSuperclass = (ParameterizedType) this.getClass().getGenericSuperclass();
        this.dataClass = (Class<D>) genericSuperclass.getActualTypeArguments()[1];
        this.toEntityFn = toEntityFn;
    }

    /**
     * Saves a single domain entity.
     * @param entity domain entity to save
     * @return a {@link Mono} emitting the saved entity
     */
    public Mono<E> save(E entity) {
        return Mono.just(entity)
                .map(this::toData)
                .flatMap(this::saveData)
                .map(this::toEntity);
    }

    /**
     * Saves multiple entities in a reactive stream.
     * @param entities stream of domain entities
     * @return a {@link Flux} emitting the saved entities
     */
    public Flux<E> saveAll(Flux<E> entities) {
        return doQueryMany(repository.saveAll(entities.map(this::toData)));
    }

    /**
     * Finds an entity by identifier.
     * @param id identifier
     * @return a {@link Mono} emitting the entity if found
     */
    public Mono<E> findById(I id) {
        return doQuery(repository.findById(id));
    }

    /**
     * Finds entities by example using Spring Data Query-by-Example.
     * @param entity example entity
     * @return a {@link Flux} with matching entities
     */
    public Flux<E> findByExample(E entity) {
        return doQueryMany(repository.findAll(of(toData(entity))));
    }

    /**
     * Deletes an entity by identifier.
     * @param id identifier
     * @return completion signal
     */
    public Mono<Void> deleteById(I id) {
        return repository.deleteById(id);
    }

    /**
     * Retrieves all entities.
     * @return a {@link Flux} of entities
     */
    public Flux<E> findAll() {
        return doQueryMany(repository.findAll());
    }

    /**
     * Maps a data query result to a domain entity.
     */
    protected Mono<E> doQuery(Mono<D> query) {
        return query.map(this::toEntity);
    }

    /**
     * Maps a data query result stream to domain entities.
     */
    protected Flux<E> doQueryMany(Flux<D> query) {
        return query.map(this::toEntity);
    }

    /**
     * Persists the data object.
     */
    protected Mono<D> saveData(D data) {
        return repository.save(data);
    }

    /**
     * Converts a domain entity to its data representation.
     */
    protected D toData(E entity) {
        return mapper.map(entity, dataClass);
    }

    /**
     * Converts a data document to its domain representation.
     */
    protected E toEntity(D data) {
        return toEntityFn.apply(data);
    }

}
