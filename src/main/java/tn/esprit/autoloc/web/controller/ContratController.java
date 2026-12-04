
package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IContratService;
import tn.esprit.autoloc.web.dto.ContratDto;
import tn.esprit.autoloc.web.mapper.ContratMapper;

import java.util.List;

@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
@Tag(name = "Contrats", description = "Gestion des contrats")
public class ContratController {

    private final IContratService service;
    private final ContratMapper mapper;

    @Operation(summary = "Lister les contrats")
    @GetMapping
    public List<ContratDto> findAll() {
        return mapper.toDtoList(service.findAll());
    }

    @Operation(summary = "Consulter un contrat")
    @ApiResponse(responseCode = "200", description = "Contrat trouvé")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @GetMapping("/{id}")
    public ContratDto findById(
            @Parameter(description = "Identifiant")
            @PathVariable Long id) {
        return mapper.toDto(service.findById(id));
    }

    @Operation(summary = "Créer un contrat")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratDto create(@Valid @RequestBody ContratDto contrat) {
        return mapper.toDto(service.create(mapper.toEntity(contrat)));
    }

    @Operation(summary = "Modifier un contrat")
    @PutMapping("/{id}")
    public ContratDto update(@PathVariable Long id, @Valid @RequestBody ContratDto contrat) {
        return mapper.toDto(service.update(id, mapper.toEntity(contrat)));
    }

    @Operation(summary = "Supprimer un contrat")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        service.deleteById(id);
    }

    @Operation(summary = "Lister les contrats signés dans l'année en cours")
    @PostMapping("/findAnneeEnCours")
    public List<ContratDto> findAnneeEnCours() {
        return mapper.toDtoList(service.findSignesAnneeEnCours());
    }
}
