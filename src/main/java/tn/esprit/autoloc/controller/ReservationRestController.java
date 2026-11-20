package tn.esprit.autoloc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/reservation")
public class ReservationRestController {

    private final IReservationService reservationService;

    public ReservationRestController(IReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // Afficher toutes les réservations
    @GetMapping("/retrieve-all-reservations")
    public List<Reservation> getReservations() {
        return reservationService.afficherToutesLesReservations();
    }

    // Afficher une réservation par ID
    @GetMapping("/retrieve-reservation/{id}")
    public ResponseEntity<Reservation> retrieveReservation(@PathVariable Long id) {
        return reservationService.afficherReservationParId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Ajouter une réservation
    @PostMapping("/add-reservation")
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    // Modifier une réservation
    @PutMapping("/modify-reservation")
    public Reservation modifyReservation(@RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    // Supprimer une réservation
    @DeleteMapping("/remove-reservation/{id}")
    public void removeReservation(@PathVariable Long id) {
        reservationService.supprimerReservation(id);
    }
}