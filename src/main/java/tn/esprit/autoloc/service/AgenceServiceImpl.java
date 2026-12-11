package tn.esprit.autoloc.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.MultipleChoicesException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.io.AgenceReporterFactory;
import tn.esprit.autoloc.io.IAgenceReporter;
import tn.esprit.autoloc.io.ReportBehavior;
import tn.esprit.autoloc.io.ReportType;
import tn.esprit.autoloc.repository.AgenceNbVehiculesDTO;
import tn.esprit.autoloc.repository.IAgenceRepository;

import java.util.List;

@Service
public class AgenceServiceImpl extends GenericServiceImpl<Agence, Long> implements IAgenceService {

    private final IVehiculeService vehiculeService;
    private final IEmployeService employeService;

    public AgenceServiceImpl(IAgenceRepository agenceRepository, IVehiculeService vehiculeService,
                             IEmployeService employeService) {
        super(agenceRepository);
        this.vehiculeService = vehiculeService;
        this.employeService = employeService;
    }

    private IAgenceRepository getRepository() {
        return (IAgenceRepository) repository;
    }

    @Override
    protected String getEntityName() {
        return "Agence";
    }

    @Override
    protected Long getId(Agence agence) {
        return agence.getIdAgence();
    }

    @Override
    protected void setFields(Agence source, Agence target) {
        target.setNom(source.getNom());
        target.setVille(source.getVille());
        target.setAdresse(source.getAdresse());
        target.setTelephone(source.getTelephone());
    }

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return (!isNew || agence.getIdAgence() == null)
                && Utils.isNotEmpty(agence.getTelephone());
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Agence agence = findById(id);
        // désaffecter le parent des enfants avant de supprimer l'agence
        if (agence.getVehicules() != null) {
            agence.getVehicules().forEach(vehicule -> vehicule.setAgence(null));
        }
        if (agence.getEmployes() != null) {
            agence.getEmployes().forEach(employe -> employe.setAgence(null));
        }
        repository.delete(agence);
    }

    @Override
    public boolean hasVehicules(Long id) {
        Agence agence = findById(id);
        return agence.getVehicules() != null && !agence.getVehicules().isEmpty();
    }

    @Override
    @Transactional
    public Agence updateAvecNvEmployes(Long id, Agence agence) {
        Agence agenceModifiee = update(id, agence);
        for (Employe employe : agence.getEmployes()) {
            agenceModifiee.addEmploye(employe);
            employeService.create(employe);
        }
        agenceModifiee.setEffectif(agence.getEmployes().size());
        return repository.save(agenceModifiee);
    }

    @Override
    public Agence findByNom(String nom) {
        List<Agence> list = getRepository().findByNom(nom);
        if (list.isEmpty()) {
            throw new ResourceNotFoundException(getEntityName(), "Nom", nom);
        }
        if (list.size() > 1) {
            throw new MultipleChoicesException(getEntityName(), "Nom", nom);
        }
        return list.get(0);
    }

    @Override
    public List<Agence> findByAdresseContaining(String adresse) {
        return getRepository().findByAdresseContaining(adresse);
    }

    @Override
    public List<AgenceNbVehiculesDTO> findAgencesAvecNbVehicules() {
        return getRepository().retrieveAgencesAvecNbVehicules();
    }

    @Override
    @Scheduled(fixedRate = 15000)
    @ReportBehavior(type = ReportType.LOGGER)
    public void controlerEffectif() {
        IAgenceReporter reporter = AgenceReporterFactory.createReport(this);
        reporter.putHeader("Contrôle de l'effectif des agences");

        for (AgenceNbVehiculesDTO agence : getRepository().retrieveAgencesAvecNbEmployes()) {
            if (agence.getEffectif() != agence.getNbEmployes()) {
                reporter.putEffectif("Agence " + agence.getIdAgence() + " (" + agence.getNom() + ") : effectif = "
                        + agence.getEffectif() + ", nbEmployes = " + agence.getNbEmployes());
            }
        }
    }

    @Override
    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append("Id :").append(agence.getIdAgence())
                .append(", Nom : ").append(agence.getNom())
                .append(", Tel : ").append(agence.getTelephone()).append("\n");

        double total = 0;

        for (Vehicule vehicule : agence.getVehicules()) {
            total += vehiculeService.calculTarif(vehicule, nbJours, offre);
        }

        stringBuilder.append("Total : ").append(total).append("\n");
        return stringBuilder.toString();
    }
}
