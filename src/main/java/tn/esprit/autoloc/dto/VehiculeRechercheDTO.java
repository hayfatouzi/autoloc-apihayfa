package tn.esprit.autoloc.dto;

import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import java.math.BigDecimal;

public record VehiculeRechercheDTO(
        Long idVehicule,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut
) {
    public static VehiculeRechercheDTO fromEntity(Vehicule entity) {
        return new VehiculeRechercheDTO(
                entity.getIdVehicule(),
                entity.getImmatriculation(),
                entity.getMarque(),
                entity.getModele(),
                entity.getCategorie(),
                entity.getTarifJournalier(),
                entity.getStatut()
        );
    }
}