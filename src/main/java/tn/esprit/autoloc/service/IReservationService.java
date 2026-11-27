package tn.esprit.autoloc.service;

import java.time.LocalDate;

import tn.esprit.autoloc.domain.Reservation;

import java.util.List;
import java.util.Optional;

public interface IReservationService {

    Reservation ajouterReservation(Reservation reservation);

    List<Reservation> afficherToutesLesReservations();

    Optional<Reservation> afficherReservationParId(Long id);

    Reservation modifierReservation(Reservation reservation);

    void supprimerReservation(Long id);

    // Scénario 14
    List<Reservation> rechercherDateDebutApres(LocalDate date);

    // Scénario 15
    List<Reservation> rechercherDateFinAvant(LocalDate date);

}
