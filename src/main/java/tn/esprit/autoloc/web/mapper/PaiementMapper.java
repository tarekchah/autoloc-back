package tn.esprit.autoloc.web.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.web.dto.PaiementDto;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PaiementMapper {

    PaiementDto toDto(Paiement paiement);

    List<PaiementDto> toDtoList(List<Paiement> paiements);

    @Mapping(target = "contrat", ignore = true)
    Paiement toEntity(PaiementDto dto);

    List<Paiement> toEntityList(List<PaiementDto> dtos);
}
