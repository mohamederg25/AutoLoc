package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ReservationDto {

    private Long idReservation;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private StatutReservation statut;

    private Long idVehicule;

    private Long idClient;

    private Long idContrat;
}
