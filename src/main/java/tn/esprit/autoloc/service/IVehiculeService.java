package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.dto.AgenceVehiculeCountDTO;
import java.math.BigDecimal;

import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;
import java.util.Optional;

public interface IVehiculeService {

    Vehicule ajouterVehicule(Vehicule vehicule);

    List<Vehicule> afficherTousLesVehicules();

    Optional<Vehicule> afficherVehiculeParId(Long id);

    Vehicule modifierVehicule(Vehicule vehicule);

    void supprimerVehicule(Long id);

    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // Scénario 1
    List<Vehicule> rechercherParMarque(String marque);

    // Scénario 2
    List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);

    // Scénario 3
    List<Vehicule> rechercherParStatut(StatutVehicule statut);

    // Scénario 5
    List<Vehicule> rechercherMarqueContenant(String texte);

    // Scénario 6
    List<Vehicule> rechercherModeleCommencant(String texte);

    // Scénario 8
    List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif);

    // Scénario 9
    List<Vehicule> rechercherTarifInferieur(BigDecimal tarif);

    // Scénario 10
    List<Vehicule> rechercherTarifSuperieurOuEgal(BigDecimal tarif);

    // Scénario 11
    List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut);

    // Scénario 12
    List<Vehicule> rechercherParCategories(CategorieVehicule categorie1, CategorieVehicule categorie2);

    // Scénario 13
    List<Vehicule> rechercherMarqueEtTarifInferieur(String marque, BigDecimal tarif);

    // Scénario 17
    List<Vehicule> rechercherStatutTarifCroissant(StatutVehicule statut);

    // Scénario 18
    List<Vehicule> rechercherTarifDecroissant();

    List<Vehicule> getVehiculesByAgence(Long idAgence);

    List<VehiculeDTO> getVehiculesDTOByAgence(Long idAgence);


    List<Object[]> countVehiculesByAgence();

    List<AgenceVehiculeCountDTO> countVehiculesByAgenceDTO();
}
