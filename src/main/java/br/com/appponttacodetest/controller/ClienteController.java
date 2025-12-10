package br.com.appponttacodetest.controller;

import br.com.appponttacodetest.domain.dto.request.ClienteRequest;
import br.com.appponttacodetest.domain.dto.response.ClienteResponse;
import br.com.appponttacodetest.service.ClienteService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/clientes")
@AllArgsConstructor
public class ClienteController {

    private final ClienteService service;


    @PostMapping
    void cria(@RequestBody @Valid ClienteRequest request) {
        service.criar(request);
    }

    @PutMapping(path = "/{id}")
    void atualiza(@PathVariable("id")Long id, @RequestBody @Valid ClienteRequest request) {
        service.atualizar(id, request);
    }

    @GetMapping(path = "/lista")
    List<ClienteResponse> lista () {
        return service.lista();
    }

    @GetMapping(path = "/{id}")
    ClienteResponse getPorId (@PathVariable("id")Long id) {
        return service.getPorId(id);
    }

    @DeleteMapping(path = "/{id}")
    void deleta (@PathVariable("id")Long id) {
        service.deletar(id);
    }

}
