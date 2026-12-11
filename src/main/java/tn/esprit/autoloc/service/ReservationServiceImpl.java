package tn.esprit.autoloc.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.ClientReservationCountDTO;
import tn.esprit.autoloc.repository.ReservationRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationServiceImpl(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> afficherToutesLesReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Optional<Reservation> afficherReservationParId(Long id) {
        return reservationRepository.findById(id);
    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void supprimerReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    // Scénario 14
    @Override
    public List<Reservation> rechercherDateDebutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    // Scénario 15
    @Override
    public List<Reservation> rechercherDateFinAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }

    @Override
    public List<Reservation> getReservationsByClient(Long idClient) {
        return reservationRepository.getReservationsByClient(idClient);
    }

    @Override
    public List<ReservationDTO> getReservationsDTOByClient(Long idClient) {
        return reservationRepository.getReservationsDTOByClient(idClient);
    }

    @Override
    public List<Object[]> countReservationsByClient() {
        return reservationRepository.countReservationsByClient();
    }

    @Override
    public List<ClientReservationCountDTO> countReservationsByClientDTO() {
        return reservationRepository.countReservationsByClientDTO();
    }
}
