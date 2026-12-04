package tn.esprit.autoloc.web;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.web.dto.MaintenanceDto;
import tn.esprit.autoloc.web.dto.VehiculeDto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DtoValidationTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void ouvrir() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void fermer() {
        factory.close();
    }

    private static <T> Set<String> champsEnErreur(T dto) {
        return validator.validate(dto).stream()
                .map(ConstraintViolation::getPropertyPath)
                .map(Object::toString)
                .collect(Collectors.toSet());
    }

    @Test
    void vehiculeValide_aucuneViolation() {
        VehiculeDto dto = new VehiculeDto(null, "123TU4567", "Kia", "Rio", CategorieVehicule.CITADINE,
                new BigDecimal("90.00"), StatutVehicule.DISPONIBLE, null, null);

        assertTrue(validator.validate(dto).isEmpty());
    }

    @Test
    void vehiculeInvalide_chaqueChampEstSignale() {
        VehiculeDto dto = new VehiculeDto(null, " ", "", null, null,
                new BigDecimal("-1"), null, null, null);

        assertEquals(Set.of("immatriculation", "marque", "modele", "categorie", "tarifJournalier", "statut"),
                champsEnErreur(dto));
    }

    @Test
    void periodeInversee_estRefusee() {
        MaintenanceDto dto = new MaintenanceDto(null, LocalDate.of(2026, 5, 10), LocalDate.of(2026, 5, 1),
                null, new VehiculeDto(1L, null, null, null, null, null, null, null, null));

        assertEquals(Set.of("periodeValide"), champsEnErreur(dto));
    }
}
