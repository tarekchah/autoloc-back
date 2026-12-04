package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record AgenceDto(
        Long idAgence,

        String nom,

        String ville,

        String adresse,

        String telephone,

        List<VehiculeSansAgenceDto> vehicules,

        // accepté dans le JSON reçu, jamais renvoyé dans la réponse
        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
        List<EmployeDto> employes,

        Integer effectif
) {
}
