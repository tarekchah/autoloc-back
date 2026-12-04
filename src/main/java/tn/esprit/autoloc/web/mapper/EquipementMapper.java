package tn.esprit.autoloc.web.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.web.dto.EquipementDto;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EquipementMapper {

    EquipementDto toDto(Equipement equipement);

    List<EquipementDto> toDtoList(List<Equipement> equipements);

    @Mapping(target = "vehicules", ignore = true)
    Equipement toEntity(EquipementDto dto);

    List<Equipement> toEntityList(List<EquipementDto> dtos);
}
