
package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IEquipementService;
import tn.esprit.autoloc.web.dto.EquipementDto;
import tn.esprit.autoloc.web.mapper.EquipementMapper;

import java.util.List;

@RestController
@RequestMapping("/equipements")
@RequiredArgsConstructor
@Tag(name = "Equipements", description = "Gestion des équipements")
public class EquipementController {

    private final IEquipementService service;
    private final EquipementMapper mapper;

    @Operation(summary = "Lister les équipements")
    @GetMapping
    public List<EquipementDto> findAll() {
        return mapper.toDtoList(service.findAll());
    }

    @Operation(summary = "Consulter un équipement")
    @ApiResponse(responseCode = "200", description = "Équipement trouvé")
    @ApiResponse(responseCode = "404", description = "Équipement introuvable")
    @GetMapping("/{id}")
    public EquipementDto findById(
            @Parameter(description = "Identifiant")
            @PathVariable Long id) {
        return mapper.toDto(service.findById(id));
    }

    @Operation(summary = "Créer un équipement")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementDto create(@Valid @RequestBody EquipementDto equipement) {
        return mapper.toDto(service.create(mapper.toEntity(equipement)));
    }

    @Operation(summary = "Modifier un équipement")
    @PutMapping("/{id}")
    public EquipementDto update(@PathVariable Long id, @Valid @RequestBody EquipementDto equipement) {
        return mapper.toDto(service.update(id, mapper.toEntity(equipement)));
    }

    @Operation(summary = "Supprimer un équipement")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        service.deleteById(id);
    }
}
