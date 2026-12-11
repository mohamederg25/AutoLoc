package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.dto.AgenceVehiculeCountDTO;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    @Query("SELECT new tn.esprit.autoloc.dto.AgenceVehiculeCountDTO(a.idAgence, a.nom, COUNT(v)) "
            + "FROM Agence a LEFT JOIN a.vehicules v "
            + "GROUP BY a.idAgence, a.nom "
            + "ORDER BY a.nom")
    List<AgenceVehiculeCountDTO> findAgencesAvecNombreVehicules();
}
