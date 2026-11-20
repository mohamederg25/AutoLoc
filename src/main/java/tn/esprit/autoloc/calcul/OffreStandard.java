package tn.esprit.autoloc.calcul;

import org.springframework.stereotype.Component;

@Component("standard")
public class OffreStandard implements IOffreStrategy {

    @Override
    public double calculer(double tarifJournalier, int jours) {
        return tarifJournalier * jours;
    }
}
