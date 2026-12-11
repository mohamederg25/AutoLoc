package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.AgenceNbVehiculesDTO;

import java.util.List;

@RequiredArgsConstructor
public abstract class AgenceServiceDecorator implements IAgenceService {

    private final IAgenceService agenceService;

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return agenceService.check(agence, isNew);
    }

    @Override
    public Agence create(Agence agence) {
        return agenceService.create(agence);
    }

    @Override
    public Agence findById(Long id) {
        return agenceService.findById(id);
    }

    @Override
    public List<Agence> findAll() {
        return agenceService.findAll();
    }

    @Override
    public Agence update(Long id, Agence agence) {
        return agenceService.update(id, agence);
    }

    @Override
    public void deleteById(Long id) {
        agenceService.deleteById(id);
    }

    @Override
    public boolean hasVehicules(Long id) {
        return agenceService.hasVehicules(id);
    }

    @Override
    public Agence updateAvecNvEmployes(Long id, Agence agence) {
        return agenceService.updateAvecNvEmployes(id, agence);
    }

    @Override
    public Agence findByNom(String nom) {
        return agenceService.findByNom(nom);
    }

    @Override
    public List<Agence> findByAdresseContaining(String adresse) {
        return agenceService.findByAdresseContaining(adresse);
    }

    @Override
    public List<AgenceNbVehiculesDTO> findAgencesAvecNbVehicules() {
        return agenceService.findAgencesAvecNbVehicules();
    }

    @Override
    public void controlerEffectif() {
        agenceService.controlerEffectif();
    }

    @Override
    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        return agenceService.simuler(agence, nbJours, offre);
    }
}
