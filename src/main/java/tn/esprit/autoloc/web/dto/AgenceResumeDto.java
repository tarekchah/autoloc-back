package tn.esprit.autoloc.web.dto;


/** Agence référencée par un véhicule ou un employé (en entrée, {@code idAgence} suffit). */
public record AgenceResumeDto(
        Long idAgence,
        String nom,
        String ville,
        String adresse,
        String telephone,
        Integer effectif
) {
}
