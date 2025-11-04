package co.com.pragma.mongo.mongo.helper;

import co.com.pragma.mongo.model.UserDomain;
import co.com.pragma.mongo.mongo.MongoDBRepository;
import co.com.pragma.mongo.mongo.MongoRepositoryAdapter;
import co.com.pragma.mongo.mongo.model.UserEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.Example;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

class AdapterOperationsTest {

    @Mock
    private MongoDBRepository repository;

    @Mock
    private ObjectMapper objectMapper;

    private MongoRepositoryAdapter adapter;

    private UserEntity entity;
    private UserDomain domain;
    private Flux<UserEntity> entities;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        adapter = new MongoRepositoryAdapter(repository, objectMapper);

        entity = UserEntity.builder()
                .id("key")
                .name("name")
                .email("mail@mail.com")
                .lastName("lastName")
                .age(12).build();
        domain = UserDomain.builder()
                .name("name")
                .email("mail@mail.com")
                .lastName("lastName")
                .age(12).build();
        entities = Flux.just(entity);

        when(objectMapper.map(any(UserEntity.class), eq(UserDomain.class))).thenReturn(domain);
        when(objectMapper.map(any(UserDomain.class), eq(UserEntity.class))).thenReturn(entity);
    }

    @Test
    void testSave() {
        when(repository.save(entity)).thenReturn(Mono.just(entity));

        StepVerifier.create(adapter.save(domain))
                .expectNextMatches(m -> m.getAge() == 12)
                .verifyComplete();
    }

    @Test
    void testSaveAll() {
        when(repository.saveAll(any(Flux.class))).thenReturn(entities);

        StepVerifier.create(adapter.saveAll(Flux.just(domain)))
                .expectNextMatches(m -> m.getAge() == 12)
                .verifyComplete();
    }

    @Test
    void testFindById() {
        when(repository.findById("key")).thenReturn(Mono.just(entity));

        StepVerifier.create(adapter.findById("key"))
                .expectNextMatches(m -> m.getAge() == 12)
                .verifyComplete();
    }

    @Test
    void testFindByExample() {
        when(repository.findAll(any(Example.class))).thenReturn(entities);

        StepVerifier.create(adapter.findByExample(domain))
                .expectNextMatches(m -> m.getAge() == 12)
                .verifyComplete();
    }

    @Test
    void testFindAll() {
        when(repository.findAll()).thenReturn(Flux.just(entity));
        StepVerifier.create(adapter.findAll())
                .expectNextMatches(m -> m.getAge() == 12)
                .verifyComplete();
    }

    @Test
    void testDeleteById() {
        when(repository.deleteById("key")).thenReturn(Mono.empty());

        StepVerifier.create(adapter.deleteById("key"))
                .verifyComplete();
    }
}
