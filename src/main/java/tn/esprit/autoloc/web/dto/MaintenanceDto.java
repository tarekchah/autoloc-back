package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record MaintenanceDto(
        Long idMaintenance,

        @NotNull(message = "La date de début est obligatoire")
        LocalDate dateDebut,

        @NotNull(message = "La date de fin est obligatoire")
        LocalDate dateFin,

        @Size(max = 255, message = "La description ne doit pas dépasser {max} caractères")
        String description,

        @NotNull(message = "Le véhicule est obligatoire")
        VehiculeDto vehicule
) {

    @JsonIgnore
    @AssertTrue(message = "La date de fin doit être égale ou postérieure à la date de début")
    public boolean isPeriodeValide() {
        // les dates absentes sont déjà signalées par @NotNull
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }
}
