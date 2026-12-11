package tn.esprit.autoloc.dto;

public class ClientReservationCountDTO {

    private final Long idClient;
    private final String nom;
    private final Long nombreReservations;

    public ClientReservationCountDTO(Long idClient, String nom, Long nombreReservations) {
        this.idClient = idClient;
        this.nom = nom;
        this.nombreReservations = nombreReservations;
    }

    public Long getIdClient() {
        return idClient;
    }

    public String getNom() {
        return nom;
    }

    public Long getNombreReservations() {
        return nombreReservations;
    }
}
