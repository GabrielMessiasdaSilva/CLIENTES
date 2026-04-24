package io.github.fatec.cliente.spring.repository.adapter;

import io.github.fatec.cliente.domain.entity.Cliente;
import io.github.fatec.cliente.domain.entity.Endereco;
import io.github.fatec.cliente.spring.repository.orm.ClienteOrmMongo;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ClienteRepositoryAdapter {

    public ClienteOrmMongo toOrm(Cliente cliente) {

        ClienteOrmMongo orm = new ClienteOrmMongo();
        orm.setId(cliente.getId());
        orm.setNome(cliente.getNome());

        if (cliente.getDataNascimento() != null) {
            orm.setDataNascimento(cliente.getDataNascimento().toString());
        }

        if (cliente.getEndereco() != null) {
            ClienteOrmMongo.EnderecoOrm e = new ClienteOrmMongo.EnderecoOrm();
            e.setLogradouro(cliente.getEndereco().getLogradouro());
            e.setNumero(cliente.getEndereco().getNumero());
            e.setCidade(cliente.getEndereco().getCidade());
            e.setEstado(cliente.getEndereco().getEstado());
            orm.setEndereco(e);
        }

        return orm;
    }

    public Cliente toDomain(ClienteOrmMongo orm) {

        Endereco endereco = null;

        if (orm.getEndereco() != null) {
            endereco = new Endereco(
                    orm.getEndereco().getLogradouro(),
                    orm.getEndereco().getNumero(),
                    orm.getEndereco().getCidade(),
                    orm.getEndereco().getEstado()
            );
        }

        return new Cliente(
                orm.getId(),
                orm.getNome(),
                orm.getDataNascimento() != null
                        ? LocalDate.parse(orm.getDataNascimento())
                        : null,
                endereco
        );
    }
}