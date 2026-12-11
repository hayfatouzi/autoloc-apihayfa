package tn.esprit.autoloc.dto;

public class AgenceVehiculeCountDTO {

    private final Long idAgence;
    private final String nom;
    private final Long nombreVehicules;

    public AgenceVehiculeCountDTO(Long idAgence, String nom, Long nombreVehicules) {
        this.idAgence = idAgence;
        this.nom = nom;
        this.nombreVehicules = nombreVehicules;
    }

    public Long getIdAgence() {
        return idAgence;
    }

    public String getNom() {
        return nom;
    }

    public Long getNombreVehicules() {
        return nombreVehicules;
    }
}
