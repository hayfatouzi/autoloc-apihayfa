package tn.esprit.autoloc.service;

import java.time.LocalDate;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.ClientReservationCountDTO;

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

    List<Reservation> getReservationsByClient(Long idClient);

    List<ReservationDTO> getReservationsDTOByClient(Long idClient);

    List<Object[]> countReservationsByClient();

    List<ClientReservationCountDTO> countReservationsByClientDTO();
}
