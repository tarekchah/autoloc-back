package tn.esprit.autoloc.web.dto;

/** Expressions régulières partagées par les DTO. */
final class ValidationPatterns {

    static final String TELEPHONE = "\\+?[0-9 ]{8,20}";
    static final String MESSAGE_TELEPHONE = "Le téléphone doit contenir de 8 à 20 chiffres (espaces et + initial autorisés)";

    private ValidationPatterns() {
    }
}
