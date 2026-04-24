package io.github.fatec.cliente.spring.controller;


import io.github.fatec.cliente.domain.entity.Cliente;
import io.github.fatec.cliente.domain.service.ClienteService;
import io.github.fatec.cliente.spring.controller.adapter.ClienteAdapterController;
import io.github.fatec.cliente.spring.controller.dto.request.ClienteRequest;
import io.github.fatec.cliente.spring.controller.dto.response.ClienteResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ClienteResponse criar(@RequestBody @Valid ClienteRequest request) {

        Cliente cliente = ClienteAdapterController.castRequest(request);
        Cliente salvo = clienteService.criarCliente(cliente);

        return ClienteAdapterController.castResponse(salvo);
    }

    @GetMapping("/{id}")
    public ClienteResponse buscarPorId(@PathVariable String id) {

        Cliente cliente = clienteService.buscarPorId(id);
        return ClienteAdapterController.castResponse(cliente);
    }

    @GetMapping
    public List<ClienteResponse> listar() {

        return clienteService.listarTodos()
                .stream()
                .map(ClienteAdapterController::castResponse)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable String id) {
        clienteService.deletar(id);
    }
}