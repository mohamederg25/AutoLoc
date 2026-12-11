package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    @Query("SELECT v FROM Vehicule v WHERE v.immatriculation = :immatriculation")
    Optional<Vehicule> findByImmatriculation(@Param("immatriculation") String immatriculation);

    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.effectif >= :effectif")
    List<Vehicule> findByEffectifAgenceSuperieurOuEgal(@Param("effectif") int effectif);

    @Query("SELECT DISTINCT v.marque FROM Vehicule v ORDER BY v.marque")
    List<String> findAllMarques();

    @Query("SELECT v FROM Vehicule v "
            + "WHERE v.tarifJournalier > (SELECT AVG(v2.tarifJournalier) FROM Vehicule v2) "
            + "ORDER BY v.tarifJournalier DESC")
    List<Vehicule> findByTarifJournalierSuperieurMoyenne();
}
