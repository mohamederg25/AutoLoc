package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface IAgenceService extends IGenericService<Agence, Long>, IAgenceSimulable {

    boolean hasVehicules(Long id);

    Agence updateAvecNvEmployes(Long id, Agence agence);

    Agence findByNom(String nom);

    List<Agence> findByAdresseContaining(String adresse);
}
