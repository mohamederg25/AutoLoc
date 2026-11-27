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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.service.IMaintenanceService;
import tn.esprit.autoloc.web.dto.MaintenanceDto;
import tn.esprit.autoloc.web.mapper.MaintenanceMapper;

import java.util.List;

@RestController
@RequestMapping("maintenances")
@RequiredArgsConstructor
@Tag(name = "Maintenances", description = "Gestion des maintenances")
public class MaintenanceController {

    private static final String ID_PATH = "/{id}";

    private final IMaintenanceService maintenanceService;

    private final MaintenanceMapper maintenanceMapper;

    @GetMapping
    public List<MaintenanceDto> findAll() {
        return maintenanceMapper.toDtoList(maintenanceService.findAll());
    }

    @GetMapping(ID_PATH)
    public MaintenanceDto findById(@PathVariable Long id) {
        return maintenanceMapper.toDto(maintenanceService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceDto create(@Valid @RequestBody MaintenanceDto maintenanceDto) {
        return maintenanceMapper.toDto(maintenanceService.create(maintenanceMapper.toEntity(maintenanceDto)));
    }

    @PutMapping(ID_PATH)
    public MaintenanceDto update(@PathVariable Long id, @Valid @RequestBody MaintenanceDto maintenanceDto) {
        return maintenanceMapper.toDto(maintenanceService.update(id, maintenanceMapper.toEntity(maintenanceDto)));
    }

    @DeleteMapping(ID_PATH)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        maintenanceService.deleteById(id);
    }
}
