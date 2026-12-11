package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long> implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;

    public VehiculeServiceImpl(IVehiculeRepository vehiculeRepository) {
        super(vehiculeRepository);
        this.vehiculeRepository = vehiculeRepository;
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
    public Vehicule findByImmatriculation(String immatriculation) {
        return vehiculeRepository.findByImmatriculation(immatriculation)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", immatriculation));
    }

    @Override
    public List<Vehicule> findByEffectifAgenceSuperieurOuEgal(int effectif) {
        return vehiculeRepository.findByEffectifAgenceSuperieurOuEgal(effectif);
    }

    @Override
    public List<String> findAllMarques() {
        return vehiculeRepository.findAllMarques();
    }

    @Override
    public List<Vehicule> findByTarifJournalierSuperieurMoyenne() {
        return vehiculeRepository.findByTarifJournalierSuperieurMoyenne();
    }

    @Override
    public Vehicule createVehiculeParDefaut() {
        String date = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        String immatriculation;
        int compteur = 1;
        do {
            immatriculation = "AUTO-" + date + "-" + String.format("%04d", compteur++);
        } while (vehiculeRepository.findByImmatriculation(immatriculation).isPresent());

        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(immatriculation);
        vehicule.setMarque("Renault");
        vehicule.setModele("Clio");
        vehicule.setCategorie(CategorieVehicule.CITADINE);
        vehicule.setTarifJournalier(new BigDecimal("120.00"));
        vehicule.setStatut(StatutVehicule.DISPONIBLE);

        return create(vehicule);
    }
}
