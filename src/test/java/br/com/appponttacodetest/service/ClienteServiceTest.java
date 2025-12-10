package br.com.appponttacodetest.service;

import br.com.appponttacodetest.PonttaCodeTestApplicationTests;
import br.com.appponttacodetest.domain.dto.response.ClienteResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class ClienteServiceTest extends PonttaCodeTestApplicationTests {

    @Autowired
    private ClienteService clienteService;

    @Test
    void listaClientesComSucesso() {
        List<ClienteResponse> lista = clienteService.lista();
        Assertions.assertNotNull(lista);
        Assertions.assertFalse(lista.isEmpty());
    }


}
