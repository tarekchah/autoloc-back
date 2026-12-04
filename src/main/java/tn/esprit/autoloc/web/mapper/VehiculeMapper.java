package tn.esprit.autoloc.web.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.AgenceResumeDto;
import tn.esprit.autoloc.web.dto.VehiculeDto;
import tn.esprit.autoloc.web.dto.VehiculeSansAgenceDto;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = EquipementMapper.class)
public interface VehiculeMapper {

    VehiculeDto toDto(Vehicule vehicule);

    List<VehiculeDto> toDtoList(List<Vehicule> vehicules);

    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeDto dto);

    List<Vehicule> toEntityList(List<VehiculeDto> dtos);

    VehiculeSansAgenceDto toSansAgenceDto(Vehicule vehicule);

    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeSansAgenceDto dto);

    AgenceResumeDto toResumeDto(Agence agence);

    @Mapping(target = "vehicules", ignore = true)
    @Mapping(target = "employes", ignore = true)
    Agence toEntity(AgenceResumeDto dto);
}
