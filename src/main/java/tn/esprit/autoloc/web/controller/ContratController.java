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
import tn.esprit.autoloc.service.IContratService;
import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.web.mapper.ContratMapper;

import java.util.List;

@RestController
@RequestMapping("contrats")
@RequiredArgsConstructor
@Tag(name = "Contrats", description = "Gestion des contrats de location")
public class ContratController {

    private static final String ID_PATH = "/{id}";

    private final IContratService contratService;

    private final ContratMapper contratMapper;

    @GetMapping
    public List<ContratDTO> findAll() {
        return contratMapper.toDtoList(contratService.findAll());
    }

    @GetMapping(ID_PATH)
    public ContratDTO findById(@PathVariable Long id) {
        return contratMapper.toDto(contratService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratDTO create(@Valid @RequestBody ContratDTO contratDto) {
        return contratMapper.toDto(contratService.create(contratMapper.fromDto(contratDto)));
    }

    @PutMapping(ID_PATH)
    public ContratDTO update(@PathVariable Long id, @Valid @RequestBody ContratDTO contratDto) {
        return contratMapper.toDto(contratService.update(id, contratMapper.fromDto(contratDto)));
    }

    @DeleteMapping(ID_PATH)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        contratService.deleteById(id);
    }

    @GetMapping("/anneeEnCours")
    public List<ContratDTO> findContratsAnneeEnCours() {
        return contratMapper.toDtoList(contratService.findContratsAnneeEnCours());
    }
}
