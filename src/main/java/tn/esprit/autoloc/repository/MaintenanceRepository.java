package tn.esprit.autoloc.repository;

import java.util.List;
import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Maintenance;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    // Scénario 16
    List<Maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);

}
