package br.com.appponttacodetest.mapper;

import br.com.appponttacodetest.domain.dto.request.ClienteRequest;
import br.com.appponttacodetest.domain.dto.response.ClienteResponse;
import br.com.appponttacodetest.domain.entities.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ClienteMapper {

    ClienteMapper INSTANCE = Mappers.getMapper(ClienteMapper.class);

    @Mapping(target = "id", ignore = true)
    Cliente apply(ClienteRequest request);

    @Mapping(target = "id", ignore = true)
    void update(@MappingTarget Cliente cliente, ClienteRequest request);

    ClienteResponse toResponse(Cliente cliente);
}
