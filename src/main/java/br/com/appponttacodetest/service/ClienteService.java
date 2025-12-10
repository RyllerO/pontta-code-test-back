package br.com.appponttacodetest.service;


import br.com.appponttacodetest.domain.dto.request.ClienteRequest;
import br.com.appponttacodetest.domain.dto.response.ClienteResponse;
import br.com.appponttacodetest.domain.entities.Cliente;
import br.com.appponttacodetest.mapper.ClienteMapper;
import br.com.appponttacodetest.repository.ClienteRespository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ClienteService {

    private final ClienteRespository clienteRespository;
    private ClienteRespository respository;

    public void criar(ClienteRequest request) {
        Cliente cliente = ClienteMapper.INSTANCE.apply(request);
        respository.save(cliente);
    }

    public void atualizar(Long id, ClienteRequest request) {
        Cliente cliente = findById(id);
        ClienteMapper.INSTANCE.update(cliente, request);
        respository.save(cliente);
    }

    public List<ClienteResponse> lista() {
        return clienteRespository.findAll().stream().map(ClienteMapper.INSTANCE::toResponse).toList();
    }

    public ClienteResponse getPorId(Long id) {
        return ClienteMapper.INSTANCE.toResponse(findById(id));
    }

    public Cliente findById(Long id) {
        return respository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recurso não encontrado"));
    }

    public void deletar(Long id) {
        Cliente cliente = findById(id);
        respository.delete(cliente);
    }

}
