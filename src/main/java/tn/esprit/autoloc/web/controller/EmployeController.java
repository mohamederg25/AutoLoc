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
import tn.esprit.autoloc.service.IEmployeService;
import tn.esprit.autoloc.web.dto.EmployeDto;
import tn.esprit.autoloc.web.mapper.EmployeMapper;

import java.util.List;

@RestController
@RequestMapping("employes")
@RequiredArgsConstructor
@Tag(name = "Employés", description = "Gestion des employés")
public class EmployeController {

    private static final String ID_PATH = "/{id}";

    private final IEmployeService employeService;

    private final EmployeMapper employeMapper;

    @GetMapping
    public List<EmployeDto> findAll() {
        return employeMapper.toDtoList(employeService.findAll());
    }

    @GetMapping(ID_PATH)
    public EmployeDto findById(@PathVariable Long id) {
        return employeMapper.toDto(employeService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeDto create(@Valid @RequestBody EmployeDto employeDto) {
        return employeMapper.toDto(employeService.create(employeMapper.toEntity(employeDto)));
    }

    @PutMapping(ID_PATH)
    public EmployeDto update(@PathVariable Long id, @Valid @RequestBody EmployeDto employeDto) {
        return employeMapper.toDto(employeService.update(id, employeMapper.toEntity(employeDto)));
    }

    @DeleteMapping(ID_PATH)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        employeService.deleteById(id);
    }
}
