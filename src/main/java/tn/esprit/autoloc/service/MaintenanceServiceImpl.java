package tn.esprit.autoloc.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.repository.MaintenanceRepository;

import java.util.List;
import java.util.Optional;

@Service
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final MaintenanceRepository maintenanceRepository;

    public MaintenanceServiceImpl(MaintenanceRepository maintenanceRepository) {
        this.maintenanceRepository = maintenanceRepository;
    }

    @Override
    public Maintenance ajouterMaintenance(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public List<Maintenance> afficherToutesLesMaintenances() {
        return maintenanceRepository.findAll();
    }

    @Override
    public Optional<Maintenance> afficherMaintenanceParId(Long id) {
        return maintenanceRepository.findById(id);
    }

    @Override
    public Maintenance modifierMaintenance(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public void supprimerMaintenance(Long id) {
        maintenanceRepository.deleteById(id);
    }

    // Scénario 16
    @Override
    public List<Maintenance> rechercherDateFinEntre(LocalDate debut, LocalDate fin) {
        return maintenanceRepository.findByDateFinBetween(debut, fin);
    }

}
