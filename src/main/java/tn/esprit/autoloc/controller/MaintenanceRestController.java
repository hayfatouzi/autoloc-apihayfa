package tn.esprit.autoloc.controller;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import tn.esprit.autoloc.dto.MaintenanceRechercheDTO;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.IMaintenanceService;

import java.util.List;

@RestController
@RequestMapping("/maintenance")
public class MaintenanceRestController {

    private final IMaintenanceService maintenanceService;

    public MaintenanceRestController(IMaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    // Afficher toutes les maintenances
    @GetMapping("/retrieve-all-maintenances")
    public List<Maintenance> getMaintenances() {
        return maintenanceService.afficherToutesLesMaintenances();
    }

    // Afficher une maintenance par ID
    @GetMapping("/retrieve-maintenance/{id}")
    public ResponseEntity<Maintenance> retrieveMaintenance(@PathVariable Long id) {
        return maintenanceService.afficherMaintenanceParId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Ajouter une maintenance
    @PostMapping("/add-maintenance")
    public Maintenance addMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.ajouterMaintenance(maintenance);
    }

    // Modifier une maintenance
    @PutMapping("/modify-maintenance")
    public Maintenance modifyMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.modifierMaintenance(maintenance);
    }

    // Supprimer une maintenance
    @DeleteMapping("/remove-maintenance/{id}")
    public void removeMaintenance(@PathVariable Long id) {
        maintenanceService.supprimerMaintenance(id);
    }

    // Scénario 16
    @GetMapping("/date-fin-entre/{debut}/{fin}")
    public List<MaintenanceRechercheDTO> rechercherDateFinEntre(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut, @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return maintenanceService.rechercherDateFinEntre(debut, fin).stream().map(MaintenanceRechercheDTO::fromEntity).toList();
    }

}
