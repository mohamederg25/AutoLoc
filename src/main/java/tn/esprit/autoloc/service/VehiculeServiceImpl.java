package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.calcul.IOffreStrategy;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long> implements IVehiculeService {

    private final Map<String, IOffreStrategy> offres;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;

    public VehiculeServiceImpl(IVehiculeRepository vehiculeRepository, Map<String, IOffreStrategy> offres,
                               IAgenceRepository agenceRepository, IEquipementRepository equipementRepository) {
        super(vehiculeRepository);
        this.offres = offres;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
    }

    private IVehiculeRepository getRepository() {
        return (IVehiculeRepository) repository;
    }

    @Override
    protected String getEntityName() {
        return "Vehicule";
    }

    @Override
    protected Long getId(Vehicule vehicule) {
        return vehicule.getIdVehicule();
    }

    @Override
    protected void setFields(Vehicule source, Vehicule target) {
        target.setImmatriculation(source.getImmatriculation());
        target.setMarque(source.getMarque());
        target.setModele(source.getModele());
        target.setCategorie(source.getCategorie());
        target.setTarifJournalier(source.getTarifJournalier());
        target.setStatut(source.getStatut());
    }

    @Override
    public boolean check(Vehicule vehicule, boolean isNew) {
        return !isNew || vehicule.getIdVehicule() == null;
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Vehicule vehicule = findById(id);
        // retirer le véhicule de son agence pour que la cascade PERSIST n'annule pas la suppression
        if (vehicule.getAgence() != null) {
            vehicule.getAgence().getVehicules().remove(vehicule);
        }
        repository.delete(vehicule);
    }

    @Override
    public double calculTarif(Vehicule vehicule, int jours, VehiculeOffre offre) {
        double tarifJournalier = vehicule.getTarifJournalier().doubleValue();
        return offres.get(offre.getBeanName()).calculer(tarifJournalier, jours);
    }

    @Override
    @Transactional
    public void desaffecterAgence(Long idVehicule) {
        findById(idVehicule).setAgence(null);
    }

    @Override
    @Transactional
    public void affecterAgence(Long idVehicule, Long idAgence) {
        findById(idVehicule).setAgence(agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", String.valueOf(idAgence))));
    }

    @Override
    @Transactional
    public void affecterEquipement(Long idVehicule, Long idEquipement) {
        findById(idVehicule).getEquipements().add(equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", String.valueOf(idEquipement))));
    }

    @Override
    public List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarifJournalier) {
        return getRepository().findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(tarifJournalier);
    }

    @Override
    public Vehicule findByImmatriculation(String immatriculation) {
        return getRepository().retrieveVehiculeByImmatriculation(immatriculation)
                .orElseThrow(() -> new ResourceNotFoundException(getEntityName(), "Immatriculation", immatriculation));
    }

    @Override
    public List<Vehicule> findByEffectifAgence(int effectif) {
        return getRepository().retrieveVehiculesByEffectifAgence(effectif);
    }

    @Override
    public List<String> findMarques() {
        return getRepository().retrieveMarques();
    }

    @Override
    public List<Vehicule> findAboveAverageTarif() {
        return getRepository().retrieveVehiculesAboveAverageTarif();
    }

    @Override
    @Transactional
    public int ajouterVehiculeParDefaut() {
        return getRepository().insertVehiculeParDefaut();
    }
}
