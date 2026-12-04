package tn.esprit.autoloc.service;

import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {
    double calculTarif(Vehicule vehicule, int jours, VehiculeOffre offre);
    Vehicule desaffecte(Long id);
    Vehicule affecte(Long id, Long idAgence);
    Vehicule affecteEquipemment(Long id, Long idEquipement);
    List<Vehicule> findByTarifMinimum(BigDecimal tarif);
    Vehicule findByImmatriculation(String immatriculation);
    List<Vehicule> findByEffectifAgence(int effectif);
    List<String> findMarques();
    List<Vehicule> findByTarifSuperieurMoyenne();
    Vehicule ajouterVehiculeParDefaut();
}