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
import tn.esprit.autoloc.service.IEquipementService;
import tn.esprit.autoloc.web.dto.EquipementDto;
import tn.esprit.autoloc.web.mapper.EquipementMapper;

import java.util.List;

@RestController
@RequestMapping("equipements")
@RequiredArgsConstructor
@Tag(name = "Équipements", description = "Gestion des équipements")
public class EquipementController {

    private static final String ID_PATH = "/{id}";

    private final IEquipementService equipementService;

    private final EquipementMapper equipementMapper;

    @GetMapping
    public List<EquipementDto> findAll() {
        return equipementMapper.toDtoList(equipementService.findAll());
    }

    @GetMapping(ID_PATH)
    public EquipementDto findById(@PathVariable Long id) {
        return equipementMapper.toDto(equipementService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementDto create(@Valid @RequestBody EquipementDto equipementDto) {
        return equipementMapper.toDto(equipementService.create(equipementMapper.toEntity(equipementDto)));
    }

    @PutMapping(ID_PATH)
    public EquipementDto update(@PathVariable Long id, @Valid @RequestBody EquipementDto equipementDto) {
        return equipementMapper.toDto(equipementService.update(id, equipementMapper.toEntity(equipementDto)));
    }

    @DeleteMapping(ID_PATH)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        equipementService.deleteById(id);
    }
}
