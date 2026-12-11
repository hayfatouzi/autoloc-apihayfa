
package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Equipement;

import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.dto.AgenceVehiculeCountDTO;
import java.util.List;
import java.util.Optional;

@Service
public class VehiculeServiceImpl implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;

    public VehiculeServiceImpl(
            VehiculeRepository vehiculeRepository,
            AgenceRepository agenceRepository,
            EquipementRepository equipementRepository) {

        this.vehiculeRepository = vehiculeRepository;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
    }

    // Ajouter un véhicule
    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    // Afficher tous les véhicules
    @Override
    public List<Vehicule> afficherTousLesVehicules() {
        return vehiculeRepository.findAll();
    }

    // Afficher un véhicule par ID
    @Override
    public Optional<Vehicule> afficherVehiculeParId(Long id) {
        return vehiculeRepository.findById(id);
    }

    // Modifier un véhicule
    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    // Supprimer un véhicule
    @Override
    public void supprimerVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    // Affecter un véhicule à une agence
    @Override
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Agence agence = agenceRepository.findById(idAgence).orElse(null);

        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    // Affecter un équipement à un véhicule
    @Override
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);

        vehicule.getEquipements().add(equipement);

        return vehiculeRepository.save(vehicule);
    }

    // Désaffecter un équipement d'un véhicule
    @Override
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);

        vehicule.getEquipements().remove(equipement);

        return vehiculeRepository.save(vehicule);
    }

    // Scénario 1
    @Override
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    // Scénario 2
    @Override
    public List<Vehicule> rechercherParCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    // Scénario 3
    @Override
    public List<Vehicule> rechercherParStatut(StatutVehicule statut) {
        return vehiculeRepository.findByStatut(statut);
    }

    // Scénario 5
    @Override
    public List<Vehicule> rechercherMarqueContenant(String texte) {
        return vehiculeRepository.findByMarqueContaining(texte);
    }

    // Scénario 6
    @Override
    public List<Vehicule> rechercherModeleCommencant(String texte) {
        return vehiculeRepository.findByModeleStartingWith(texte);
    }

    // Scénario 8
    @Override
    public List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    // Scénario 9
    @Override
    public List<Vehicule> rechercherTarifInferieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    // Scénario 10
    @Override
    public List<Vehicule> rechercherTarifSuperieurOuEgal(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    // Scénario 11
    @Override
    public List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut) {
        return vehiculeRepository.findByMarqueAndStatut(marque, statut);
    }

    // Scénario 12
    @Override
    public List<Vehicule> rechercherParCategories(CategorieVehicule categorie1, CategorieVehicule categorie2) {
        return vehiculeRepository.findByCategorieOrCategorie(categorie1, categorie2);
    }

    // Scénario 13
    @Override
    public List<Vehicule> rechercherMarqueEtTarifInferieur(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    // Scénario 17
    @Override
    public List<Vehicule> rechercherStatutTarifCroissant(StatutVehicule statut) {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(statut);
    }

    // Scénario 18
    @Override
    public List<Vehicule> rechercherTarifDecroissant() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }
    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    @Override
    public List<VehiculeDTO> getVehiculesDTOByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesDTOByAgence(idAgence);
    }


    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }

    @Override
    public List<AgenceVehiculeCountDTO> countVehiculesByAgenceDTO() {
        return vehiculeRepository.countVehiculesByAgenceDTO();
    }
}
