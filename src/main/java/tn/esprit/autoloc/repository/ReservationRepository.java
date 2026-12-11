package tn.esprit.autoloc.repository;

import java.util.List;
import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.ClientReservationCountDTO;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Scénario 14
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // Scénario 15
    List<Reservation> findByDateFinBefore(LocalDate date);

    @Query("SELECT r FROM Reservation r " +
            "JOIN r.client c " +
            "WHERE c.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    @Query("SELECT new tn.esprit.autoloc.dto.ReservationDTO(r.idReservation, r.dateDebut, r.dateFin, r.statut) " +
            "FROM Reservation r " +
            "JOIN r.client c " +
            "WHERE c.idClient = :idClient")
    List<ReservationDTO> getReservationsDTOByClient(@Param("idClient") Long idClient);

    @Query("""
            SELECT c.idClient, c.nom, COUNT(r)
            FROM Client c
            LEFT JOIN c.reservations r
            GROUP BY c.idClient, c.nom
            """)
    List<Object[]> countReservationsByClient();

    @Query("""
            SELECT new tn.esprit.autoloc.dto.ClientReservationCountDTO(c.idClient, c.nom, COUNT(r))
            FROM Client c
            LEFT JOIN c.reservations r
            GROUP BY c.idClient, c.nom
            """)
    List<ClientReservationCountDTO> countReservationsByClientDTO();
}
