package tn.esprit.autoloc.exception;

public class MultichoicesException extends RuntimeException {
    public MultichoicesException(String ressource, String attribut, Object valeur) {
        super("Plusieurs résultats (" + ressource + ") avec " + attribut + " : " + valeur);
    }
}
