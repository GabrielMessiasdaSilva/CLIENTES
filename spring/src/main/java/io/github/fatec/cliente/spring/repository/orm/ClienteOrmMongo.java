package io.github.fatec.cliente.spring.repository.orm;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "clientes")
public class ClienteOrmMongo {

    @Id
    private String id;
    private String nome;
    private String dataNascimento;
    private EnderecoOrm endereco;

    public static class EnderecoOrm {
        private String logradouro;
        private String numero;
        private String cidade;
        private String estado;

        public String getLogradouro() { return logradouro; }
        public void setLogradouro(String logradouro) { this.logradouro = logradouro; }

        public String getNumero() { return numero; }
        public void setNumero(String numero) { this.numero = numero; }

        public String getCidade() { return cidade; }
        public void setCidade(String cidade) { this.cidade = cidade; }

        public String getEstado() { return estado; }
        public void setEstado(String estado) { this.estado = estado; }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }

    public EnderecoOrm getEndereco() { return endereco; }
    public void setEndereco(EnderecoOrm endereco) { this.endereco = endereco; }
}