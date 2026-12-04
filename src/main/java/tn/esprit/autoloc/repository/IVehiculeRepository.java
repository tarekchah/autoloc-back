package tn.esprit.autoloc.repository;

import java.util.Optional;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(BigDecimal tarif);

    @Query("select v from Vehicule v where v.immatriculation = :immatriculation")
    Optional<Vehicule> chercherParImmatriculation(@Param("immatriculation") String immatriculation);

    @Query("select v from Vehicule v where v.agence.effectif >= :effectif")
    List<Vehicule> chercherParEffectifAgence(@Param("effectif") int effectif);

    @Query("select distinct v.marque from Vehicule v order by v.marque")
    List<String> listerMarques();

    @Query("""
            select v from Vehicule v
            where v.tarifJournalier > (select avg(autre.tarifJournalier) from Vehicule autre)
            order by v.tarifJournalier desc
            """)
    List<Vehicule> chercherTarifSuperieurMoyenne();
}
