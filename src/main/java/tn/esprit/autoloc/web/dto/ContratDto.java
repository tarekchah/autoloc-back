package tn.esprit.autoloc.web.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ContratDto(
        Long idContrat,

        LocalDate dateSignature,

        BigDecimal montantTotal,

        Boolean valide,

        List<PaiementDto> paiements
) {
}
