package tn.esprit.autoloc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.service.IEquipementService;

import java.util.List;

@RestController
@RequestMapping("/equipement")
public class EquipementRestController {

    private final IEquipementService equipementService;

    public EquipementRestController(IEquipementService equipementService) {
        this.equipementService = equipementService;
    }

    // Afficher tous les équipements
    @GetMapping("/retrieve-all-equipements")
    public List<Equipement> getEquipements() {
        return equipementService.afficherTousLesEquipements();
    }

    // Afficher un équipement par ID
    @GetMapping("/retrieve-equipement/{id}")
    public ResponseEntity<Equipement> retrieveEquipement(@PathVariable Long id) {
        return equipementService.afficherEquipementParId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Ajouter un équipement
    @PostMapping("/add-equipement")
    public Equipement addEquipement(@RequestBody Equipement equipement) {
        return equipementService.ajouterEquipement(equipement);
    }

    // Modifier un équipement
    @PutMapping("/modify-equipement")
    public Equipement modifyEquipement(@RequestBody Equipement equipement) {
        return equipementService.modifierEquipement(equipement);
    }

    // Supprimer un équipement
    @DeleteMapping("/remove-equipement/{id}")
    public void removeEquipement(@PathVariable Long id) {
        equipementService.supprimerEquipement(id);
    }
}