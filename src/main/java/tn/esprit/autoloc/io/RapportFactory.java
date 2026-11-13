package tn.esprit.autoloc.io;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RapportFactory {

    private final RapportTexte texte;
    private final RapportConsole console;

    public IRapport getRapport(String type) {
        return switch (type) {
            case "TEXTE" -> texte;
            case "CONSOLE" -> console;
            default -> throw new IllegalArgumentException();
        };
    }
}
