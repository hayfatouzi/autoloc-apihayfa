package tn.esprit.autoloc.repository;

import java.util.List;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Vehicule;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.dto.AgenceVehiculeCountDTO;
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Scénario 1
    List<Vehicule> findByMarque(String marque);

    // Scénario 2
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // Scénario 3
    List<Vehicule> findByStatut(StatutVehicule statut);

    // Scénario 5
    List<Vehicule> findByMarqueContaining(String texte);

    // Scénario 6
    List<Vehicule> findByModeleStartingWith(String texte);

    // Scénario 8
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 9
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // Scénario 10
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // Scénario 11
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Scénario 12
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    // Scénario 13
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // Scénario 17
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // Scénario 18
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    @Query("SELECT v FROM Vehicule v " +
            "JOIN v.agence a " +
            "WHERE a.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(
            @Param("idAgence") Long idAgence);


    @Query("SELECT new tn.esprit.autoloc.dto.VehiculeDTO(v.marque, v.modele) " +
            "FROM Vehicule v " +
            "JOIN v.agence a " +
            "WHERE a.idAgence = :idAgence")
    List<VehiculeDTO> getVehiculesDTOByAgence(
            @Param("idAgence") Long idAgence);

    @Query("""
            SELECT a.idAgence, a.nom, COUNT(v)
            FROM Agence a
            LEFT JOIN a.vehicules v
            GROUP BY a.idAgence, a.nom
            """)
    List<Object[]> countVehiculesByAgence();

    @Query("""
            SELECT new tn.esprit.autoloc.dto.AgenceVehiculeCountDTO(a.idAgence, a.nom, COUNT(v))
            FROM Agence a
            LEFT JOIN a.vehicules v
            GROUP BY a.idAgence, a.nom
            """)
    List<AgenceVehiculeCountDTO> countVehiculesByAgenceDTO();
}
