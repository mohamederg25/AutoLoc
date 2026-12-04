package tn.esprit.autoloc.exception;

public class MultipleChoicesException extends RuntimeException {
    public MultipleChoicesException(String ressource, String field, String valeur) {
        super(ressource + " trouvé plusieurs fois avec " + field + " '" + valeur + "'");
    }
}
