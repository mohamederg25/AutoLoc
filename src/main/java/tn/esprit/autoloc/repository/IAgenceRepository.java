package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    List<Agence> findByNom(String nom);

    List<Agence> findByAdresseContaining(String adresse);

    @Query("SELECT new tn.esprit.autoloc.repository.AgenceNbVehiculesDTO(a.idAgence, a.nom, COUNT(v)) " +
            "FROM Agence a LEFT JOIN a.vehicules v " +
            "GROUP BY a.idAgence, a.nom")
    List<AgenceNbVehiculesDTO> retrieveAgencesAvecNbVehicules();

    @Query("SELECT new tn.esprit.autoloc.repository.AgenceNbVehiculesDTO(a.idAgence, a.nom, a.effectif, COUNT(e)) " +
            "FROM Agence a LEFT JOIN a.employes e " +
            "GROUP BY a.idAgence, a.nom, a.effectif")
    List<AgenceNbVehiculesDTO> retrieveAgencesAvecNbEmployes();
}
