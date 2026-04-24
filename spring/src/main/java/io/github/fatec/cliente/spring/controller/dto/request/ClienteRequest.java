package io.github.fatec.cliente.spring.controller.dto.request;

import java.time.LocalDate;

public record ClienteRequest(
        String nome,
        LocalDate dataNascimento,
        EnderecoRequest endereco
) {
    public record EnderecoRequest(
            String logradouro,
            String numero,
            String cidade,
            String estado
    ) {}
}