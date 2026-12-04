package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import tn.esprit.autoloc.domain.ModePaiement;
import java.math.BigDecimal;
import java.time.LocalDate;

public record PaiementDto(
        Long idPaiement,

        @NotNull(message = "Le montant est obligatoire")
        @Positive(message = "Le montant doit être strictement positif")
        @Digits(integer = 8, fraction = 2, message = "Le montant accepte au plus {integer} chiffres et {fraction} décimales")
        BigDecimal montant,

        @NotNull(message = "La date de paiement est obligatoire")
        LocalDate datePaiement,

        @NotNull(message = "Le mode de paiement est obligatoire")
        ModePaiement modePaiement
) {
}
