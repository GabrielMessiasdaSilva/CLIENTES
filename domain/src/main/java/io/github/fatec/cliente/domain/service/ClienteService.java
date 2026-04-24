package io.github.fatec.cliente.domain.service;

import io.github.fatec.cliente.domain.entity.Cliente;
import io.github.fatec.cliente.domain.repository.ClienteRepository;

import java.util.List;

public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente criarCliente(Cliente cliente) {

        validarCliente(cliente);

        return clienteRepository.salvar(cliente);
    }

    public Cliente buscarPorId(String id) {
        return clienteRepository.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.listarTodos();
    }

    public void deletar(String id) {
        clienteRepository.deletarPorId(id);
    }

    private void validarCliente(Cliente cliente) {

        if (cliente.getNome() == null || cliente.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }

        if (cliente.getEndereco() == null) {
            throw new IllegalArgumentException("Endereço é obrigatório");
        }

    }
}