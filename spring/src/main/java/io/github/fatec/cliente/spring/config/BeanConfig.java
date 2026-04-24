package io.github.fatec.cliente.spring.config;

import io.github.fatec.cliente.domain.repository.ClienteRepository;
import io.github.fatec.cliente.domain.service.ClienteService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public ClienteService clienteService(ClienteRepository repository) {
        return new ClienteService(repository);
    }
}