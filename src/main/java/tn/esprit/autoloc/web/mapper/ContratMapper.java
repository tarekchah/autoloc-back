package tn.esprit.autoloc.web.mapper;

import java.util.List;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ContratDto;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = PaiementMapper.class)
public interface ContratMapper {

    ContratDto toDto(Contrat contrat);

    List<ContratDto> toDtoList(List<Contrat> contrats);

    @Mapping(target = "reservation", ignore = true)
    Contrat toEntity(ContratDto dto);

    List<Contrat> toEntityList(List<ContratDto> dtos);

    /** Renseigne le côté propriétaire de la relation (clé étrangère des paiements). */
    @AfterMapping
    default void lierPaiements(@MappingTarget Contrat contrat) {
        if (contrat.getPaiements() != null) {
            contrat.getPaiements().forEach(paiement -> paiement.setContrat(contrat));
        }
    }
}
