package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ContratDto(
        Long idContrat,

        @NotNull(message = "La date de signature est obligatoire")
        LocalDate dateSignature,

        @NotNull(message = "Le montant total est obligatoire")
        @Positive(message = "Le montant total doit être strictement positif")
        @Digits(integer = 8, fraction = 2, message = "Le montant total accepte au plus {integer} chiffres et {fraction} décimales")
        BigDecimal montantTotal,

        @NotNull(message = "Le champ valide est obligatoire")
        Boolean valide,

        List<@Valid PaiementDto> paiements
) {
}
