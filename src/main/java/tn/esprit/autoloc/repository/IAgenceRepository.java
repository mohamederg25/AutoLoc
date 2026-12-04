package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;
import java.util.Optional;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    Optional<Agence> findByNom(String nom);

    List<Agence> findByAdresseContaining(String adresse);
}
