package tn.esprit.autoloc.web.dto;

import java.time.LocalDate;

public record MaintenanceDto(
        Long idMaintenance,

        LocalDate dateDebut,

        LocalDate dateFin,

        String description,

        VehiculeDto vehicule
) {
}
