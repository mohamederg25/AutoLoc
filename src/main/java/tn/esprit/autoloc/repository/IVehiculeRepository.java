package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(BigDecimal tarifJournalier);

    @Query("SELECT v FROM Vehicule v WHERE v.immatriculation = :immatriculation")
    Optional<Vehicule> retrieveVehiculeByImmatriculation(@Param("immatriculation") String immatriculation);

    @Query("SELECT v FROM Vehicule v WHERE v.agence.effectif >= :effectif")
    List<Vehicule> retrieveVehiculesByEffectifAgence(@Param("effectif") int effectif);

    @Query("SELECT DISTINCT v.marque FROM Vehicule v")
    List<String> retrieveMarques();

    @Query("SELECT v FROM Vehicule v WHERE v.tarifJournalier > " +
            "(SELECT AVG(v2.tarifJournalier) FROM Vehicule v2) " +
            "ORDER BY v.tarifJournalier DESC")
    List<Vehicule> retrieveVehiculesAboveAverageTarif();

    @Modifying
    @Query(value = "INSERT INTO vehicule(immatriculation, marque, modele, categorie, tarif_journalier, statut) " +
            "VALUES (CONCAT('DEF-', DATE_FORMAT(NOW(), '%Y%m%d%H%i%s')), 'Default', 'Default', 'CITADINE', 50, 'DISPONIBLE')",
            nativeQuery = true)
    int insertVehiculeParDefaut();
}
