package tn.esprit.autoloc.web;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.ModePaiement;
import tn.esprit.autoloc.web.dto.ContratDto;
import tn.esprit.autoloc.web.dto.PaiementDto;
import tn.esprit.autoloc.web.mapper.ContratMapper;
import tn.esprit.autoloc.web.mapper.ContratMapperImpl;
import tn.esprit.autoloc.web.mapper.PaiementMapperImpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.util.ReflectionTestUtils.setField;

class MapperTest {

    @Test
    void contrat_lesPaiementsSontRattachesAuContrat() {
        ContratMapper mapper = new ContratMapperImpl();
        setField(mapper, "paiementMapper", new PaiementMapperImpl());
        ContratDto dto = new ContratDto(null, LocalDate.of(2026, 1, 1), new BigDecimal("300"), true,
                List.of(new PaiementDto(null, new BigDecimal("100"), LocalDate.of(2026, 1, 2), ModePaiement.CARTE)));

        Contrat contrat = mapper.toEntity(dto);

        assertFalse(contrat.getPaiements().isEmpty());
        contrat.getPaiements().forEach(paiement -> assertSame(contrat, paiement.getContrat()));
    }
}
