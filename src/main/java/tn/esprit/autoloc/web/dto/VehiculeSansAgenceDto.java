package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import java.math.BigDecimal;
import java.util.List;

/** Véhicule imbriqué dans une agence : sans le champ {@code agence}, pour éviter la boucle. */
public record VehiculeSansAgenceDto(
        Long idVehicule,

        String immatriculation,

        String marque,

        String modele,

        CategorieVehicule categorie,

        BigDecimal tarifJournalier,

        StatutVehicule statut,

        List<EquipementDto> equipements
) {
}
