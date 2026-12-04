package tn.esprit.autoloc.service;

import java.time.ZoneId;
import java.time.Year;
import java.time.Month;
import java.util.List;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.IContratRepository;

@Service
public class ContratServiceImpl extends GenericServiceImpl<Contrat, Long> implements IContratService {

    public ContratServiceImpl(IContratRepository repository) {
        super(repository);
    }

    @Override
    protected String getEntityName() {
        return "Contrat";
    }

    @Override
    protected Long getId(Contrat entity) {
        return entity.getIdContrat();
    }

    @Override
    protected void setFields(Contrat source, Contrat target) {
        target.setDateSignature(source.getDateSignature());
        target.setMontantTotal(source.getMontantTotal());
        target.setValide(source.isValide());
        // les paiements sont en lecture seule : ils ne sont pas copiés
    }

    @Override
    public boolean check(Contrat entity, boolean isNew) {
        return entity.getDateSignature() != null
                && entity.getMontantTotal() != null
                && entity.getMontantTotal().signum() > 0;
    }

    @Override
    public List<Contrat> findSignesAnneeEnCours() {
        Year annee = Year.now(ZoneId.systemDefault());
        return ((IContratRepository) repository).chercherSignesEntre(annee.atDay(1), annee.atMonth(Month.DECEMBER).atEndOfMonth());
    }
}
