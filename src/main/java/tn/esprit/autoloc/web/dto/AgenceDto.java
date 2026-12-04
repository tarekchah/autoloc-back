package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.util.List;

public record AgenceDto(
        Long idAgence,

        @NotBlank(message = "Le nom de l'agence est obligatoire")
        @Size(max = 50, message = "Le nom ne doit pas dépasser {max} caractères")
        String nom,

        @NotBlank(message = "La ville est obligatoire")
        @Size(max = 50, message = "La ville ne doit pas dépasser {max} caractères")
        String ville,

        @NotBlank(message = "L'adresse est obligatoire")
        @Size(max = 100, message = "L'adresse ne doit pas dépasser {max} caractères")
        String adresse,

        @NotBlank(message = "Le téléphone est obligatoire")
        @Pattern(regexp = ValidationPatterns.TELEPHONE, message = ValidationPatterns.MESSAGE_TELEPHONE)
        String telephone,

        List<@Valid VehiculeSansAgenceDto> vehicules,

        // accepté dans le JSON reçu, jamais renvoyé dans la réponse
        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
        List<@Valid EmployeDto> employes,

        @PositiveOrZero(message = "L'effectif ne peut pas être négatif")
        Integer effectif
) {
}
