package br.com.appponttacodetest.controller;

import br.com.appponttacodetest.PonttaCodeTestApplicationTests;
import br.com.appponttacodetest.domain.dto.request.ClienteRequest;
import org.junit.jupiter.api.Test;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectWriter;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class ClienteControllerTest extends PonttaCodeTestApplicationTests {

    private final String URL_BASE = "/clientes";

    @Test
    void testCriaClienteComSucesso () throws Exception {
        ClienteRequest request = new ClienteRequest();
        request.setNome("Joao");
        request.setEndereco("Rua 9 Bairro 77");
        request.setTelefone("779988445566");

        ObjectWriter objectWriter = new ObjectMapper().writer().withDefaultPrettyPrinter();
        String jsonRequest = objectWriter.writeValueAsString(request);

        mockMvc
                .perform(post(URL_BASE)
                        .content(jsonRequest)
                        .contentType("application/json"))
                .andExpect(status().is(200));
    }

}
