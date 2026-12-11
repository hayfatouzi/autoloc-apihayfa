package tn.esprit.autoloc.controller;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import java.math.BigDecimal;
import tn.esprit.autoloc.dto.VehiculeRechercheDTO;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.dto.AgenceVehiculeCountDTO;
import java.util.List;

@RestController
@RequestMapping("/vehicule")
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    public VehiculeRestController(IVehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    // Afficher tous les véhicules
    @GetMapping("/retrieve-all-vehicules")
    public List<Vehicule> getVehicules() {
        return vehiculeService.afficherTousLesVehicules();
    }

    // Afficher un véhicule par ID
    @GetMapping("/retrieve-vehicule/{id}")
    public ResponseEntity<Vehicule> retrieveVehicule(@PathVariable Long id) {
        return vehiculeService.afficherVehiculeParId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Ajouter un véhicule
    @PostMapping("/add-vehicule")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    // Modifier un véhicule
    @PutMapping("/modify-vehicule")
    public Vehicule modifyVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    // Supprimer un véhicule
    @DeleteMapping("/remove-vehicule/{id}")
    public void removeVehicule(@PathVariable Long id) {
        vehiculeService.supprimerVehicule(id);
    }

    // Affecter un véhicule à une agence
    @PutMapping("/affecter-vehicule/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {

        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    // Affecter un équipement à un véhicule
    @PutMapping("/affecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    // Désaffecter un équipement d'un véhicule
    @PutMapping("/desaffecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // Scénario 1
    @GetMapping("/rechercher-par-marque/{marque}")
    public List<Vehicule> rechercherParMarque(@PathVariable String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    // Scénario 2
    @GetMapping("/rechercher-par-categorie/{categorie}")
    public List<Vehicule> rechercherParCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    // Scénario 3
    @GetMapping("/rechercher-par-statut/{statut}")
    public List<Vehicule> rechercherParStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.rechercherParStatut(statut);
    }

    // Scénario 5
    @GetMapping("/marque-contient/{texte}")
    public List<VehiculeRechercheDTO> rechercherMarqueContenant(@PathVariable String texte) {
        return vehiculeService.rechercherMarqueContenant(texte).stream().map(VehiculeRechercheDTO::fromEntity).toList();
    }

    // Scénario 6
    @GetMapping("/modele-commence-par/{texte}")
    public List<VehiculeRechercheDTO> rechercherModeleCommencant(@PathVariable String texte) {
        return vehiculeService.rechercherModeleCommencant(texte).stream().map(VehiculeRechercheDTO::fromEntity).toList();
    }

    // Scénario 8
    @GetMapping("/tarif-superieur/{tarif}")
    public List<VehiculeRechercheDTO> rechercherTarifSuperieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieur(tarif).stream().map(VehiculeRechercheDTO::fromEntity).toList();
    }

    // Scénario 9
    @GetMapping("/tarif-inferieur/{tarif}")
    public List<VehiculeRechercheDTO> rechercherTarifInferieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.rechercherTarifInferieur(tarif).stream().map(VehiculeRechercheDTO::fromEntity).toList();
    }

    // Scénario 10
    @GetMapping("/tarif-superieur-ou-egal/{tarif}")
    public List<VehiculeRechercheDTO> rechercherTarifSuperieurOuEgal(@PathVariable BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieurOuEgal(tarif).stream().map(VehiculeRechercheDTO::fromEntity).toList();
    }

    // Scénario 11
    @GetMapping("/marque-et-statut/{marque}/{statut}")
    public List<VehiculeRechercheDTO> rechercherParMarqueEtStatut(@PathVariable String marque, @PathVariable StatutVehicule statut) {
        return vehiculeService.rechercherParMarqueEtStatut(marque, statut).stream().map(VehiculeRechercheDTO::fromEntity).toList();
    }

    // Scénario 12
    @GetMapping("/categorie-ou-categorie/{categorie1}/{categorie2}")
    public List<VehiculeRechercheDTO> rechercherParCategories(@PathVariable CategorieVehicule categorie1, @PathVariable CategorieVehicule categorie2) {
        return vehiculeService.rechercherParCategories(categorie1, categorie2).stream().map(VehiculeRechercheDTO::fromEntity).toList();
    }

    // Scénario 13
    @GetMapping("/marque-et-tarif-inferieur/{marque}/{tarif}")
    public List<VehiculeRechercheDTO> rechercherMarqueEtTarifInferieur(@PathVariable String marque, @PathVariable BigDecimal tarif) {
        return vehiculeService.rechercherMarqueEtTarifInferieur(marque, tarif).stream().map(VehiculeRechercheDTO::fromEntity).toList();
    }

    // Scénario 17
    @GetMapping("/statut-tarif-croissant/{statut}")
    public List<VehiculeRechercheDTO> rechercherStatutTarifCroissant(@PathVariable StatutVehicule statut) {
        return vehiculeService.rechercherStatutTarifCroissant(statut).stream().map(VehiculeRechercheDTO::fromEntity).toList();
    }

    // Scénario 18
    @GetMapping("/tarif-decroissant")
    public List<VehiculeRechercheDTO> rechercherTarifDecroissant() {
        return vehiculeService.rechercherTarifDecroissant().stream().map(VehiculeRechercheDTO::fromEntity).toList();
    }
    @GetMapping("/jpql/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(
            @PathVariable Long idAgence) {

        return vehiculeService.getVehiculesByAgence(idAgence);
    }
    @GetMapping("/dto/agence/{idAgence}")
    public List<VehiculeDTO> getVehiculesDTOByAgence(
            @PathVariable Long idAgence) {

        return vehiculeService.getVehiculesDTOByAgence(idAgence);
    }


    @GetMapping("/jpql/count-by-agence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }

    @GetMapping("/dto/count-by-agence")
    public List<AgenceVehiculeCountDTO> countVehiculesByAgenceDTO() {
        return vehiculeService.countVehiculesByAgenceDTO();
    }
}
