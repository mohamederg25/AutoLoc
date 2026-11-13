package tn.esprit.autoloc.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.io.RapportFactory;

@Service
@Primary
public class AgenceConsoleDecorator extends AgenceServiceDecorator {

    private final RapportFactory rapportFactory;

    public AgenceConsoleDecorator(@Qualifier("agenceServiceImpl") IAgenceService agenceService,
                                  RapportFactory rapportFactory) {
        super(agenceService);
        this.rapportFactory = rapportFactory;
    }

    @Override
    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        return rapportFactory.getRapport("CONSOLE").generer(super.simuler(agence, nbJours, offre));
    }
}
