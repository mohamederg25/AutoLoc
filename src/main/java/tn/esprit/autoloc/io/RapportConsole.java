package tn.esprit.autoloc.io;

import org.springframework.stereotype.Component;

@Component
public class RapportConsole implements IRapport {

    @Override
    public String generer(String rapport) {
        String[] lignes = rapport.split("\n");
        System.out.println(lignes[0]);
        return lignes[1];
    }
}
