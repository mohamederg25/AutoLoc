package tn.esprit.autoloc.io;

import org.springframework.stereotype.Component;

@Component
public class RapportTexte implements IRapport {

    @Override
    public String generer(String rapport) {
        return rapport;
    }
}
