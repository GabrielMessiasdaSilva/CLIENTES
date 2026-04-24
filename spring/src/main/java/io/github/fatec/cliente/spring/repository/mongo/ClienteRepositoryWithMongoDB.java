package io.github.fatec.cliente.spring.repository.mongo;

import io.github.fatec.cliente.spring.repository.orm.ClienteOrmMongo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ClienteRepositoryWithMongoDB
        extends MongoRepository<ClienteOrmMongo, String> {
}