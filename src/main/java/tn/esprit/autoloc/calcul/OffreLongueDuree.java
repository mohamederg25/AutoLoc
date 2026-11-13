package tn.esprit.autoloc.calcul;

import org.springframework.stereotype.Component;

@Component("LONGUE_DUREE")
public class OffreLongueDuree implements IOffreStrategy {

    @Override
    public double calculer(double tarifJournalier, int jours) {
        double total = tarifJournalier * 0.75 * jours;
        if (total > 2000) {
            return total * 0.95;
        }
        return total;
    }
}
