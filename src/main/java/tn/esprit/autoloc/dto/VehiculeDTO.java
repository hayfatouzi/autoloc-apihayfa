package tn.esprit.autoloc.dto;

public class VehiculeDTO {

    private String marque;
    private String modele;

    public VehiculeDTO(String marque, String modele) {
        this.marque = marque;
        this.modele = modele;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }
}