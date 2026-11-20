package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;

import java.util.List;
import java.util.Optional;

public interface IReservationService {

    Reservation ajouterReservation(Reservation reservation);

    List<Reservation> afficherToutesLesReservations();

    Optional<Reservation> afficherReservationParId(Long id);

    Reservation modifierReservation(Reservation reservation);

    void supprimerReservation(Long id);
}