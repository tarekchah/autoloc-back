package tn.esprit.autoloc.web;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        // détail par champ, présent uniquement pour les erreurs de validation
        @JsonInclude(JsonInclude.Include.NON_EMPTY) Map<String, String> errors
) {
    public ErrorResponse(LocalDateTime timestamp, int status, String error, String message, String path) {
        this(timestamp, status, error, message, path, Map.of());
    }
}
