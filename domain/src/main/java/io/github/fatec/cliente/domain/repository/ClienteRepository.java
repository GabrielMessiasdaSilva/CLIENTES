package io.github.fatec.cliente.domain.repository;

import io.github.fatec.cliente.domain.entity.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository {

    Cliente salvar(Cliente cliente);

    Optional<Cliente> buscarPorId(String id);

    List<Cliente> listarTodos();

    void deletarPorId(String id);
}