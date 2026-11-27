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
import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationDto;
import tn.esprit.autoloc.web.mapper.ReservationMapper;

import java.util.List;

@RestController
@RequestMapping("reservations")
@RequiredArgsConstructor
@Tag(name = "Réservations", description = "Gestion des réservations")
public class ReservationController {

    private static final String ID_PATH = "/{id}";

    private final IReservationService reservationService;

    private final ReservationMapper reservationMapper;

    @GetMapping
    public List<ReservationDto> findAll() {
        return reservationMapper.toDtoList(reservationService.findAll());
    }

    @GetMapping(ID_PATH)
    public ReservationDto findById(@PathVariable Long id) {
        return reservationMapper.toDto(reservationService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationDto create(@Valid @RequestBody ReservationDto reservationDto) {
        return reservationMapper.toDto(reservationService.create(reservationMapper.toEntity(reservationDto)));
    }

    @PutMapping(ID_PATH)
    public ReservationDto update(@PathVariable Long id, @Valid @RequestBody ReservationDto reservationDto) {
        return reservationMapper.toDto(reservationService.update(id, reservationMapper.toEntity(reservationDto)));
    }

    @DeleteMapping(ID_PATH)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        reservationService.deleteById(id);
    }
}
