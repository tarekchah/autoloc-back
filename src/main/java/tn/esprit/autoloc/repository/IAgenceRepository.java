package tn.esprit.autoloc.repository;

import tn.esprit.autoloc.repository.dto.AgenceNbVehicules;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence , Long> {
    List<Agence> findByNom(String nom);

    List<Agence> findByAdresseContainingIgnoreCase(String adresse);

    @Query("""
            select new tn.esprit.autoloc.repository.dto.AgenceNbVehicules(a.idAgence, a.nom, a.ville, count(v))
            from Agence a left join a.vehicules v
            group by a.idAgence, a.nom, a.ville
            order by a.nom
            """)
    List<AgenceNbVehicules> compterVehiculesParAgence();
}
