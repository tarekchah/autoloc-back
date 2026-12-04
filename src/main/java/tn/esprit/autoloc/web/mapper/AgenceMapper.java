package tn.esprit.autoloc.web.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceDto;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {VehiculeMapper.class, EmployeMapper.class})
public interface AgenceMapper {

    // les employés sont en écriture seule : inutile de les charger pour la réponse
    @Mapping(target = "employes", ignore = true)
    AgenceDto toDto(Agence agence);

    List<AgenceDto> toDtoList(List<Agence> agences);

    Agence toEntity(AgenceDto dto);

    List<Agence> toEntityList(List<AgenceDto> dtos);
}
