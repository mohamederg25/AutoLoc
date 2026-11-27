package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.HashSet;
import java.util.Set;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AgenceDto {

    private Long idAgence;

    private String nom;

    private String ville;

    private String adresse;

    private String telephone;

    private int effectif;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Set<VehiculeDto> vehicules = new HashSet<>();

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Set<EmployeDto> employes = new HashSet<>();
}
