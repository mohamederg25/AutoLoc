package tn.esprit.autoloc.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.io.AgenceReporterFactory;
import tn.esprit.autoloc.io.IAgenceReporter;
import tn.esprit.autoloc.io.ReportBehavior;
import tn.esprit.autoloc.io.ReportType;

@Service
@Primary
public class AgenceConsoleDecorator extends AgenceServiceDecorator {

    public AgenceConsoleDecorator(@Qualifier("agenceServiceImpl") IAgenceService agenceService) {
        super(agenceService);
    }

    @Override
    @ReportBehavior(type = ReportType.HYBRID)
    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        String[] lignes = super.simuler(agence, nbJours, offre).split("\n");
        IAgenceReporter reporter = AgenceReporterFactory.createReport(this);
        reporter.putHeader(lignes[0]);
        reporter.putTarif(lignes[1]);
        return reporter.getString();
    }
}
