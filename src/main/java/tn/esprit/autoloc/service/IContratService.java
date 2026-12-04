package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.domain.Contrat;

public interface IContratService extends IGenericService<Contrat, Long> {
    List<Contrat> findSignesAnneeEnCours();
}