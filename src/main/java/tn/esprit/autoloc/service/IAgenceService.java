package tn.esprit.autoloc.service;

import tn.esprit.autoloc.repository.dto.AgenceNbVehicules;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;


public interface IAgenceService extends IGenericService<Agence, Long> {
    boolean hasVehicules(Long id);

    Agence findByNom(String nom);

    List<Agence> findByAdresse(String partie);

    List<AgenceNbVehicules> findNbVehiculesParAgence();
}
