package tn.esprit.autoloc.web.controller;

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
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("vehicules")
@RequiredArgsConstructor
@Tag(name = "Véhicules", description = "Gestion des véhicules")
public class VehiculeController {

    private static final String ID_PATH = "/{id}";

    private final IVehiculeService vehiculeService;

    private final VehiculeMapper vehiculeMapper;

    @GetMapping
    public List<VehiculeDTO> findAll() {
        return vehiculeMapper.toDtoList(vehiculeService.findAll());
    }

    @GetMapping(ID_PATH)
    public VehiculeDTO findById(@PathVariable Long id) {
        return vehiculeMapper.toDto(vehiculeService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO create(@Valid @RequestBody VehiculeDTO vehiculeDto) {
        return vehiculeMapper.toDto(vehiculeService.create(vehiculeMapper.fromDto(vehiculeDto)));
    }

    @PutMapping(ID_PATH)
    public VehiculeDTO update(@PathVariable Long id, @Valid @RequestBody VehiculeDTO vehiculeDto) {
        return vehiculeMapper.toDto(vehiculeService.update(id, vehiculeMapper.fromDto(vehiculeDto)));
    }

    @DeleteMapping(ID_PATH)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @PutMapping("/{idVehicule}/desaffecter")
    public void desaffecterAgence(@PathVariable Long idVehicule) {
        vehiculeService.desaffecterAgence(idVehicule);
    }

    @PutMapping("/{idVehicule}/agences/{idAgence}")
    public void affecterAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        vehiculeService.affecterAgence(idVehicule, idAgence);
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public void affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PostMapping("/findByTarif")
    public List<VehiculeDTO> findByTarifJournalierGreaterThanEqual(@RequestParam BigDecimal tarifJournalier) {
        return vehiculeMapper.toDtoList(vehiculeService.findByTarifJournalierGreaterThanEqual(tarifJournalier));
    }

    @PostMapping("/findByImmatriculation")
    public VehiculeDTO findByImmatriculation(@RequestParam String immatriculation) {
        return vehiculeMapper.toDto(vehiculeService.findByImmatriculation(immatriculation));
    }

    @PostMapping("/findByEffectifAgence")
    public List<VehiculeDTO> findByEffectifAgence(@RequestParam int effectif) {
        return vehiculeMapper.toDtoList(vehiculeService.findByEffectifAgence(effectif));
    }

    @GetMapping("/marques")
    public List<String> findMarques() {
        return vehiculeService.findMarques();
    }

    @GetMapping("/aboveAverageTarif")
    public List<VehiculeDTO> findAboveAverageTarif() {
        return vehiculeMapper.toDtoList(vehiculeService.findAboveAverageTarif());
    }

    @PostMapping("/ajouterParDefaut")
    @ResponseStatus(HttpStatus.CREATED)
    public int ajouterVehiculeParDefaut() {
        return vehiculeService.ajouterVehiculeParDefaut();
    }
}
