package tn.esprit.autoloc.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String ressource, String id) {
        this(ressource, "l'identifiant", id);
    }

    public ResourceNotFoundException(String ressource, String field, String valeur) {
        super(ressource + " introuvable avec " + field + " '" + valeur + "'");
    }
}
