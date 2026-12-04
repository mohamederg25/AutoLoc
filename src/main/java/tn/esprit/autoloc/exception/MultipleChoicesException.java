package tn.esprit.autoloc.exception;

public class MultipleChoicesException extends RuntimeException {
    public MultipleChoicesException(String ressource, String field, String valeur) {
        super(ressource + " trouvés plusieurs fois avec " + field + " '" + valeur + "'");
    }
}
