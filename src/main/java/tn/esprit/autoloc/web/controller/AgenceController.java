package tn.esprit.autoloc.web.controller;

import tn.esprit.autoloc.repository.dto.AgenceNbVehicules;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.service.IAgenceEmployes;
import tn.esprit.autoloc.service.IAgenceService;
import tn.esprit.autoloc.web.dto.AgenceDto;
import tn.esprit.autoloc.web.mapper.AgenceMapper;
import tn.esprit.autoloc.service.IAgenceSimulation;

import java.util.List;

@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
@Tag(name = "Agences", description = "Gestion des agences de location")
public class AgenceController {

    private final IAgenceService agenceService;
    private final AgenceMapper mapper;
    private final IAgenceSimulation simulation;
    private final IAgenceEmployes agenceEmployes;

    @Operation(summary = "Lister les agences")
    @ApiResponse(responseCode = "200", description = "Liste des agences")
    @GetMapping
    public List<AgenceDto> findAll() {
        return mapper.toDtoList(agenceService.findAll());
    }

    @Operation(summary = "Consulter une agence")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @GetMapping("/{id}")
    public AgenceDto findById(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        return mapper.toDto(agenceService.findById(id));
    }

    @Operation(summary = "Créer une agence")
    @ApiResponse(responseCode = "201", description = "Agence créée")
    @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant fourni")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceDto create(@Valid @RequestBody AgenceDto agence) {
        return mapper.toDto(agenceService.create(mapper.toEntity(agence)));
    }

    @Operation(summary = "Modifier une agence")
    @ApiResponse(responseCode = "200", description = "Agence modifiée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("/{id}")
    public AgenceDto update(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id,
                         @Valid @RequestBody AgenceDto agence) {
        return mapper.toDto(agenceService.update(id, mapper.toEntity(agence)));
    }

    @Operation(summary = "Supprimer une agence")
    @ApiResponse(responseCode = "204", description = "Agence supprimée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        agenceService.deleteById(id);
    }

    @GetMapping("/{agence}/simuler")
    public String simuler(@PathVariable("agence") Long idAgence,
                          @RequestParam int jours,
                          @RequestParam VehiculeOffre offre) {
        return simulation.simuler(agenceService.findById(idAgence), jours, offre);
    }

    @Operation(summary = "Mettre à jour une agence et ajouter de nouveaux employés")
    @PutMapping("/{id}/employes")
    public AgenceDto updateAvecEmployes(@PathVariable Long id, @Valid @RequestBody AgenceDto agence) {
        return mapper.toDto(agenceEmployes.updateAvecEmployes(id, mapper.toEntity(agence)));
    }

    @Operation(summary = "Rechercher une agence par son nom exact")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "300", description = "Plusieurs agences portent ce nom")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @PostMapping("/findByNom")
    public AgenceDto findByNom(@RequestParam String nom) {
        return mapper.toDto(agenceService.findByNom(nom));
    }

    @Operation(summary = "Rechercher les agences par une partie de l'adresse")
    @PostMapping("/findByAdresse")
    public List<AgenceDto> findByAdresse(@RequestParam String adresse) {
        return mapper.toDtoList(agenceService.findByAdresse(adresse));
    }

    @Operation(summary = "Lister les agences avec leur nombre de véhicules")
    @PostMapping("/nbVehicules")
    public List<AgenceNbVehicules> findNbVehicules() {
        return agenceService.findNbVehiculesParAgence();
    }
}
