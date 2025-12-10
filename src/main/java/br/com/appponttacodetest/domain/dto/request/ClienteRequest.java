package br.com.appponttacodetest.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClienteRequest {

    @NotBlank(message = "Nome do cliente não pode estar em branco")
    private String nome;

    @NotBlank(message = "Endereco do cliente não pode estar em branco")
    private String endereco;

    private String telefone;
}

