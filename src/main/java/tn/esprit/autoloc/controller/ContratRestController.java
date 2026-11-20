package tn.esprit.autoloc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;

import java.util.List;

@RestController
@RequestMapping("/contrat")
public class ContratRestController {

    private final IContratService contratService;

    public ContratRestController(IContratService contratService) {
        this.contratService = contratService;
    }

    // Afficher tous les contrats
    @GetMapping("/retrieve-all-contrats")
    public List<Contrat> getContrats() {
        return contratService.afficherTousLesContrats();
    }

    // Afficher un contrat par ID
    @GetMapping("/retrieve-contrat/{id}")
    public ResponseEntity<Contrat> retrieveContrat(@PathVariable Long id) {
        return contratService.afficherContratParId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Ajouter un contrat
    @PostMapping("/add-contrat")
    public Contrat addContrat(@RequestBody Contrat contrat) {
        return contratService.ajouterContrat(contrat);
    }

    // Modifier un contrat
    @PutMapping("/modify-contrat")
    public Contrat modifyContrat(@RequestBody Contrat contrat) {
        return contratService.modifierContrat(contrat);
    }

    // Supprimer un contrat
    @DeleteMapping("/remove-contrat/{id}")
    public void removeContrat(@PathVariable Long id) {
        contratService.supprimerContrat(id);
    }
}