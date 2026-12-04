package tn.esprit.autoloc.service;

import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {

    double calculTarif(Vehicule vehicule, int jours, VehiculeOffre offre);

    void desaffecterAgence(Long idVehicule);

    void affecterAgence(Long idVehicule, Long idAgence);

    void affecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarifJournalier);

    Vehicule findByImmatriculation(String immatriculation);

    List<Vehicule> findByEffectifAgence(int effectif);

    List<String> findMarques();

    List<Vehicule> findAboveAverageTarif();

    int ajouterVehiculeParDefaut();
}
