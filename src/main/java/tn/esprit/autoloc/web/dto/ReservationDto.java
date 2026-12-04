package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.domain.StatutReservation;
import java.time.LocalDate;

public record ReservationDto(
        Long idReservation,

        @NotNull(message = "La date de début est obligatoire")
        LocalDate dateDebut,

        @NotNull(message = "La date de fin est obligatoire")
        LocalDate dateFin,

        @NotNull(message = "Le statut est obligatoire")
        StatutReservation statut,

        @NotNull(message = "Le client est obligatoire")
        ClientDto client,

        @NotNull(message = "Le véhicule est obligatoire")
        VehiculeDto vehicule,

        ContratDto contrat
) {

    @JsonIgnore
    @AssertTrue(message = "La date de fin doit être égale ou postérieure à la date de début")
    public boolean isPeriodeValide() {
        // les dates absentes sont déjà signalées par @NotNull
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }
}
