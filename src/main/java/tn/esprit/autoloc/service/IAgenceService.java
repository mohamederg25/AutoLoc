package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.AgenceNbVehiculesDTO;

import java.util.List;

public interface IAgenceService extends IGenericService<Agence, Long>, IAgenceSimulable {

    boolean hasVehicules(Long id);

    Agence updateAvecNvEmployes(Long id, Agence agence);

    Agence findByNom(String nom);

    List<Agence> findByAdresseContaining(String adresse);

    List<AgenceNbVehiculesDTO> findAgencesAvecNbVehicules();

    void controlerEffectif();
}
