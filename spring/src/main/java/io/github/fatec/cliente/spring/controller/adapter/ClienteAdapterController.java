package io.github.fatec.cliente.spring.controller.adapter;

import io.github.fatec.cliente.domain.entity.Cliente;
import io.github.fatec.cliente.domain.entity.Endereco;
import io.github.fatec.cliente.spring.controller.dto.request.ClienteRequest;
import io.github.fatec.cliente.spring.controller.dto.response.ClienteResponse;

import java.util.UUID;

public class ClienteAdapterController {

    private ClienteAdapterController() {}

    public static Cliente castRequest(ClienteRequest request) {

        Endereco endereco = new Endereco(
                request.endereco().logradouro(),
                request.endereco().numero(),
                request.endereco().cidade(),
                request.endereco().estado()
        );

        return new Cliente(
                UUID.randomUUID().toString(),
                request.nome(),
                request.dataNascimento(),
                endereco
        );
    }

    public static Cliente castRequestWithId(String id, ClienteRequest request) {

        Endereco endereco = new Endereco(
                request.endereco().logradouro(),
                request.endereco().numero(),
                request.endereco().cidade(),
                request.endereco().estado()
        );

        return new Cliente(
                id,
                request.nome(),
                request.dataNascimento(),
                endereco
        );
    }

    public static ClienteResponse castResponse(Cliente cliente) {

        return new ClienteResponse(
                cliente.getId(),
                cliente.getNome(),
                cliente.getDataNascimento(),
                new ClienteResponse.EnderecoResponse(
                        cliente.getEndereco().getLogradouro(),
                        cliente.getEndereco().getNumero(),
                        cliente.getEndereco().getCidade(),
                        cliente.getEndereco().getEstado()
                )
        );
    }
}