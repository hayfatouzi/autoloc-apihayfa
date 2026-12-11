package tn.esprit.autoloc.controller;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.ClientReservationCountDTO;
import tn.esprit.autoloc.dto.ReservationRechercheDTO;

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

    // Scénario 14
    @GetMapping("/date-debut-apres/{date}")
    public List<ReservationRechercheDTO> rechercherDateDebutApres(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.rechercherDateDebutApres(date).stream().map(ReservationRechercheDTO::fromEntity).toList();
    }

    // Scénario 15
    @GetMapping("/date-fin-avant/{date}")
    public List<ReservationRechercheDTO> rechercherDateFinAvant(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.rechercherDateFinAvant(date).stream().map(ReservationRechercheDTO::fromEntity).toList();
    }

    @GetMapping("/jpql/client/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable("idClient") Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @GetMapping("/dto/client/{idClient}")
    public List<ReservationDTO> getReservationsDTOByClient(@PathVariable("idClient") Long idClient) {
        return reservationService.getReservationsDTOByClient(idClient);
    }


    @GetMapping("/jpql/count-by-client")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }

    @GetMapping("/dto/count-by-client")
    public List<ClientReservationCountDTO> countReservationsByClientDTO() {
        return reservationService.countReservationsByClientDTO();
    }
}
