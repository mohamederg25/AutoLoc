package tn.esprit.autoloc.repository;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AgenceNbVehiculesDTO {

    private Long idAgence;
    private String nom;
    private Long nbVehicules;
    private int effectif;
    private Long nbEmployes;

    public AgenceNbVehiculesDTO(Long idAgence, String nom, Long nbVehicules) {
        this.idAgence = idAgence;
        this.nom = nom;
        this.nbVehicules = nbVehicules;
    }

    public AgenceNbVehiculesDTO(Long idAgence, String nom, int effectif, Long nbEmployes) {
        this.idAgence = idAgence;
        this.nom = nom;
        this.effectif = effectif;
        this.nbEmployes = nbEmployes;
    }
}
