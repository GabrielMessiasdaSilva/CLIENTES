package io.github.fatec.cliente.spring.repository;

import io.github.fatec.cliente.domain.entity.Cliente;
import io.github.fatec.cliente.domain.repository.ClienteRepository;
import io.github.fatec.cliente.spring.repository.adapter.ClienteRepositoryAdapter;
import io.github.fatec.cliente.spring.repository.mongo.ClienteRepositoryWithMongoDB;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class ClienteRepositoryImpl implements ClienteRepository {

    private final ClienteRepositoryWithMongoDB mongo;
    private final ClienteRepositoryAdapter adapter;

    public ClienteRepositoryImpl(ClienteRepositoryWithMongoDB mongo,
                                 ClienteRepositoryAdapter adapter) {
        this.mongo = mongo;
        this.adapter = adapter;
    }

    @Override
    public Cliente salvar(Cliente cliente) {
        return adapter.toDomain(
                mongo.save(adapter.toOrm(cliente))
        );
    }

    @Override
    public Optional<Cliente> buscarPorId(String id) {
        return mongo.findById(id).map(adapter::toDomain);
    }

    @Override
    public List<Cliente> listarTodos() {
        return mongo.findAll()
                .stream()
                .map(adapter::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deletarPorId(String id) {
        mongo.deleteById(id);
    }
}