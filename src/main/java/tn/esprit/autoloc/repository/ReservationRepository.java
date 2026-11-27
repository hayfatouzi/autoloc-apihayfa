package tn.esprit.autoloc.repository;

import java.util.List;
import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Scénario 14
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // Scénario 15
    List<Reservation> findByDateFinBefore(LocalDate date);

}
