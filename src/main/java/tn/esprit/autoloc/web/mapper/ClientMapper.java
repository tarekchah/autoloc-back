package tn.esprit.autoloc.web.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientDto;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ClientMapper {

    ClientDto toDto(Client client);

    List<ClientDto> toDtoList(List<Client> clients);

    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientDto dto);

    List<Client> toEntityList(List<ClientDto> dtos);
}
