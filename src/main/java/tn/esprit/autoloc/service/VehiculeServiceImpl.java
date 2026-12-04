package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.CategorieVehicule;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.calcul.OffreStrategy;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long> implements IVehiculeService {

    // Spring injecte tous les beans OffreStrategy : clé = nom du bean (standard, weekend, longueDuree)
    private final Map<String, OffreStrategy> offres;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;

    // précision à la milliseconde : l'immatriculation est unique (20 caractères au plus)
    private static final DateTimeFormatter FORMAT_IMMATRICULATION = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

    public VehiculeServiceImpl(IVehiculeRepository repository, Map<String, OffreStrategy> offres , IAgenceRepository agenceRepository , IEquipementRepository equipementRepository) {
        super(repository);
        this.offres = offres;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
    }

    private IVehiculeRepository getRepository() {
        return (IVehiculeRepository) repository;
    }

    @Override
    protected String getEntityName() {
        return "Vehicule";
    }

    @Override
    protected Long getId(Vehicule entity) {
        return entity.getIdVehicule();
    }

    @Override
    protected void setFields(Vehicule source, Vehicule target) {
        target.setImmatriculation(source.getImmatriculation());
        target.setMarque(source.getMarque());
        target.setModele(source.getModele());
        target.setCategorie(source.getCategorie());
        target.setTarifJournalier(source.getTarifJournalier());
        target.setStatut(source.getStatut());
        target.setAgence(source.getAgence());
    }

    @Override
    public boolean check(Vehicule entity, boolean isNew) {
        return Utils.isNotEmpty(entity.getImmatriculation())
                && Utils.isNotEmpty(entity.getMarque())
                && Utils.isNotEmpty(entity.getModele())
                && entity.getCategorie() != null
                && entity.getStatut() != null
                && entity.getTarifJournalier() != null
                && entity.getTarifJournalier().signum() > 0;
    }


    @Override
    public double calculTarif(Vehicule vehicule, int nbJours, VehiculeOffre offre) {
        OffreStrategy strategie = offres.get(offre.getNomBean());
        if (strategie == null) {
            throw new IllegalArgumentException("Offre non supportée : " + offre);
        }
        return strategie.calculerTotal(vehicule.getTarifJournalier().doubleValue(), nbJours);
    }

    @Override
    @Transactional
    public Vehicule desaffecte(Long id) {
        var vehicule = findById(id);
        vehicule.setAgence(null);
        return repository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecte(Long id, Long idAgence) {
        var vehicule = findById(id);
        var agence = agenceRepository.findById(idAgence).orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence.toString()));
        vehicule.setAgence(agence);
        return repository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecteEquipemment(Long id, Long idEquipement) {
        var vehicule = findById(id);
        var equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", idEquipement.toString()));
        // Vehicule est le côté PROPRIÉTAIRE (@JoinTable) : l'ajout se fait ici, pas sur Equipement
        vehicule.getEquipements().add(equipement);
        return repository.save(vehicule);
    }

    @Override
    public List<Vehicule> findByTarifMinimum(BigDecimal tarif) {
        return getRepository().findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(tarif);
    }

    @Override
    public Vehicule findByImmatriculation(String immatriculation) {
        return getRepository().chercherParImmatriculation(immatriculation)
                .orElseThrow(() -> new ResourceNotFoundException(getEntityName(), "immatriculation", immatriculation));
    }

    @Override
    public List<Vehicule> findByEffectifAgence(int effectif) {
        return getRepository().chercherParEffectifAgence(effectif);
    }

    @Override
    public List<String> findMarques() {
        return getRepository().listerMarques();
    }

    @Override
    public List<Vehicule> findByTarifSuperieurMoyenne() {
        return getRepository().chercherTarifSuperieurMoyenne();
    }

    @Override
    public Vehicule ajouterVehiculeParDefaut() {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation("V-" + LocalDateTime.now(ZoneId.systemDefault()).format(FORMAT_IMMATRICULATION));
        vehicule.setMarque("Marque par défaut");
        vehicule.setModele("Modèle par défaut");
        vehicule.setCategorie(CategorieVehicule.CITADINE);
        vehicule.setTarifJournalier(BigDecimal.valueOf(100));
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        return create(vehicule);
    }
}
