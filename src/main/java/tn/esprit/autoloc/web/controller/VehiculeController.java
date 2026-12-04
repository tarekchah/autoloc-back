package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDto;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Vehicules", description = "Gestion des véhicules")
public class VehiculeController {

    private final IVehiculeService service;
    private final VehiculeMapper mapper;

    @Operation(summary = "Lister les véhicules")
    @GetMapping
    public List<VehiculeDto> findAll() { return mapper.toDtoList(service.findAll()); }

    @Operation(summary = "Consulter un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @GetMapping("/{id}")
    public VehiculeDto findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return mapper.toDto(service.findById(id));
    }

    @Operation(summary = "Créer un véhicule")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDto create(@Valid @RequestBody VehiculeDto vehicule) {
        return mapper.toDto(service.create(mapper.toEntity(vehicule)));
    }

    @Operation(summary = "Modifier un véhicule")
    @PutMapping("/{id}")
    public VehiculeDto update(@PathVariable Long id, @Valid @RequestBody VehiculeDto vehicule) {
        return mapper.toDto(service.update(id, mapper.toEntity(vehicule)));
    }

    @Operation(summary = "Supprimer un véhicule")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) { service.deleteById(id); }

    @PutMapping("/desaffecte/{id}")
    public VehiculeDto desaffecte(@PathVariable Long id) {
        return mapper.toDto(service.desaffecte(id));
    }

    @PutMapping("/affecte/{id}/{idAgence}")
    public VehiculeDto affecte(@PathVariable Long id , @PathVariable Long idAgence) {
        return mapper.toDto(service.affecte(id,idAgence));
    }

    @PutMapping("/{id}/equipement/{idEquipement}")
    public VehiculeDto affecteEquipement(@PathVariable Long id , @PathVariable Long idEquipement) {
        return mapper.toDto(service.affecteEquipemment(id,idEquipement));
    }

    @Operation(summary = "Lister les véhicules à partir d'un tarif journalier, du plus cher au moins cher")
    @PostMapping("/findByTarifMinimum")
    public List<VehiculeDto> findByTarifMinimum(@RequestParam BigDecimal tarif) {
        return mapper.toDtoList(service.findByTarifMinimum(tarif));
    }

    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @Operation(summary = "Rechercher un véhicule par son immatriculation")
    @PostMapping("/findByImmatriculation")
    public VehiculeDto findByImmatriculation(@RequestParam String immatriculation) {
        return mapper.toDto(service.findByImmatriculation(immatriculation));
    }

    @Operation(summary = "Lister les véhicules des agences à partir d'un effectif")
    @PostMapping("/findByEffectifAgence")
    public List<VehiculeDto> findByEffectifAgence(@RequestParam int effectif) {
        return mapper.toDtoList(service.findByEffectifAgence(effectif));
    }

    @Operation(summary = "Lister les marques")
    @PostMapping("/marques")
    public List<String> findMarques() {
        return service.findMarques();
    }

    @Operation(summary = "Lister les véhicules dont le tarif dépasse la moyenne, du plus cher au moins cher")
    @PostMapping("/findByTarifSuperieurMoyenne")
    public List<VehiculeDto> findByTarifSuperieurMoyenne() {
        return mapper.toDtoList(service.findByTarifSuperieurMoyenne());
    }

    @Operation(summary = "Ajouter un véhicule par défaut")
    @PostMapping("/parDefaut")
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDto ajouterVehiculeParDefaut() {
        return mapper.toDto(service.ajouterVehiculeParDefaut());
    }
}
