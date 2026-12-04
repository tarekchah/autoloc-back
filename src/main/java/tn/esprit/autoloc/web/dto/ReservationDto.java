package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.StatutReservation;
import java.time.LocalDate;

public record ReservationDto(
        Long idReservation,

        LocalDate dateDebut,

        LocalDate dateFin,

        StatutReservation statut,

        ClientDto client,

        VehiculeDto vehicule,

        ContratDto contrat
) {
}
