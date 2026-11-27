package tn.esprit.autoloc.dto;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import java.time.LocalDate;

public record ReservationRechercheDTO(
        Long idReservation,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut
) {
    public static ReservationRechercheDTO fromEntity(Reservation entity) {
        return new ReservationRechercheDTO(
                entity.getIdReservation(),
                entity.getDateDebut(),
                entity.getDateFin(),
                entity.getStatut()
        );
    }
}