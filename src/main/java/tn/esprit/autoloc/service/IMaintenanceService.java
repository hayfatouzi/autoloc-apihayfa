package tn.esprit.autoloc.service;

import java.time.LocalDate;

import tn.esprit.autoloc.domain.Maintenance;

import java.util.List;
import java.util.Optional;

public interface IMaintenanceService {

    Maintenance ajouterMaintenance(Maintenance maintenance);

    List<Maintenance> afficherToutesLesMaintenances();

    Optional<Maintenance> afficherMaintenanceParId(Long id);

    Maintenance modifierMaintenance(Maintenance maintenance);

    void supprimerMaintenance(Long id);

    // Scénario 16
    List<Maintenance> rechercherDateFinEntre(LocalDate debut, LocalDate fin);

}
