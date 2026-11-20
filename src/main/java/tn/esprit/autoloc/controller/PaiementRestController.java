package tn.esprit.autoloc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.service.IPaiementService;

import java.util.List;

@RestController
@RequestMapping("/paiement")
public class PaiementRestController {

    private final IPaiementService paiementService;

    public PaiementRestController(IPaiementService paiementService) {
        this.paiementService = paiementService;
    }

    // Afficher tous les paiements
    @GetMapping("/retrieve-all-paiements")
    public List<Paiement> getPaiements() {
        return paiementService.afficherTousLesPaiements();
    }

    // Afficher un paiement par ID
    @GetMapping("/retrieve-paiement/{id}")
    public ResponseEntity<Paiement> retrievePaiement(@PathVariable Long id) {
        return paiementService.afficherPaiementParId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Ajouter un paiement
    @PostMapping("/add-paiement")
    public Paiement addPaiement(@RequestBody Paiement paiement) {
        return paiementService.ajouterPaiement(paiement);
    }

    // Modifier un paiement
    @PutMapping("/modify-paiement")
    public Paiement modifyPaiement(@RequestBody Paiement paiement) {
        return paiementService.modifierPaiement(paiement);
    }

    // Supprimer un paiement
    @DeleteMapping("/remove-paiement/{id}")
    public void removePaiement(@PathVariable Long id) {
        paiementService.supprimerPaiement(id);
    }
}