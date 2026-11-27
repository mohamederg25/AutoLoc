package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.RoleEmploye;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EmployeDto {

    private Long idEmploye;

    private String nom;

    private String prenom;

    private RoleEmploye role;

    private Long idAgence;
}
