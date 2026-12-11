package tn.esprit.autoloc.dto;

import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;

public class ReservationDTO {

    private final Long idReservation;
    private final LocalDate dateDebut;
    private final LocalDate dateFin;
    private final StatutReservation statut;

    public ReservationDTO(Long idReservation, LocalDate dateDebut, LocalDate dateFin, StatutReservation statut) {
        this.idReservation = idReservation;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.statut = statut;
    }

    public Long getIdReservation() {
        return idReservation;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public StatutReservation getStatut() {
        return statut;
    }
}
