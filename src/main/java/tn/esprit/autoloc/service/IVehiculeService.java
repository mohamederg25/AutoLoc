package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {

    Vehicule findByImmatriculation(String immatriculation);

    List<Vehicule> findByEffectifAgenceSuperieurOuEgal(int effectif);

    List<String> findAllMarques();

    List<Vehicule> findByTarifJournalierSuperieurMoyenne();

    Vehicule createVehiculeParDefaut();
}
