package tn.esprit.autoloc.io;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class RapportConsole implements IRapport {

    @Override
    public String generer(String rapport) {
        String[] lignes = rapport.split("\n");
        log.info(lignes[0]);
        return lignes[1];
    }
}
