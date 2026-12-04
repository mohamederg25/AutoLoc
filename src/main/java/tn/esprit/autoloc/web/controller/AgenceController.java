package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.repository.AgenceNbVehiculesDTO;
import tn.esprit.autoloc.service.IAgenceService;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.web.mapper.AgenceMapper;

import java.util.List;

@RestController
@RequestMapping("agences")
@RequiredArgsConstructor
@Tag(name = "Agences", description = "Gestion des agences de location")
public class AgenceController {

    private static final String ID_PATH = "/{id}";

    private final IAgenceService agenceService;

    private final AgenceMapper agenceMapper;

    @Operation(summary = "Lister les agences")
    @ApiResponse(responseCode = "200", description = "Liste des agences")
    @GetMapping
    public List<AgenceDTO> findAll() {
        return agenceMapper.toDtoList(agenceService.findAll());
    }

    @Operation(summary = "Consulter une agence")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @GetMapping(ID_PATH)
    public AgenceDTO findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return agenceMapper.toDto(agenceService.findById(id));
    }

    @Operation(summary = "Ajouter une agence")
    @ApiResponse(responseCode = "201", description = "Agence créée")
    @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant renseigné")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceDTO create(@Valid @RequestBody AgenceDTO agence) {
        return agenceMapper.toDto(agenceService.create(agenceMapper.fromDto(agence)));
    }

    @Operation(summary = "Modifier une agence")
    @ApiResponse(responseCode = "200", description = "Agence modifiée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @PutMapping(ID_PATH)
    public AgenceDTO update(@Parameter(description = "Identifiant") @PathVariable Long id, @Valid @RequestBody AgenceDTO agence) {
        return agenceMapper.toDto(agenceService.update(id, agenceMapper.fromDto(agence)));
    }

    @Operation(summary = "Supprimer une agence")
    @ApiResponse(responseCode = "204", description = "Agence supprimée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @DeleteMapping(ID_PATH)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        agenceService.deleteById(id);
    }

    @PutMapping("/updateAvecNvEmployes" + ID_PATH)
    public AgenceDTO updateAvecNvEmployes(@PathVariable Long id, @Valid @RequestBody AgenceDTO agence) {
        return agenceMapper.toDto(agenceService.updateAvecNvEmployes(id, agenceMapper.fromDto(agence)));
    }

    @PostMapping("/findByAdresse")
    public List<AgenceDTO> findByAdresseContaining(@RequestParam String adresse) {
        return agenceMapper.toDtoList(agenceService.findByAdresseContaining(adresse));
    }

    @GetMapping(ID_PATH + "/simuler")
    public String simuler(@PathVariable Long id,
                          @RequestParam int jours,
                          @RequestParam VehiculeOffre offre) {
        return agenceService.simuler(agenceService.findById(id), jours, offre);
    }

    @GetMapping("/nbVehicules")
    public List<AgenceNbVehiculesDTO> findAgencesAvecNbVehicules() {
        return agenceService.findAgencesAvecNbVehicules();
    }

    @PostMapping("/findByNom")
    public AgenceDTO findByNom(@RequestParam String nom) {
        return agenceMapper.toDto(agenceService.findByNom(nom));
    }
}
