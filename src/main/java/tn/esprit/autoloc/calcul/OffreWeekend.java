package tn.esprit.autoloc.calcul;

import org.springframework.stereotype.Component;

@Component("WEEKEND")
public class OffreWeekend implements IOffreStrategy {

    @Override
    public double calculer(double tarifJournalier, int jours) {
        return tarifJournalier * 0.8 * jours;
    }
}
