package tn.esprit.autoloc.repository.dto;

/** Résultat d'une requête JPQL : une agence et le nombre de ses véhicules. */
public record AgenceNbVehicules(
        Long idAgence,
        String nom,
        String ville,
        Long nombreVehicules
) {
}
