package tn.esprit.autoloc.dto;

import tn.esprit.autoloc.domain.Maintenance;
import java.time.LocalDate;

public record MaintenanceRechercheDTO(
        Long idMaintenance,
        LocalDate dateDebut,
        LocalDate dateFin,
        String description
) {
    public static MaintenanceRechercheDTO fromEntity(Maintenance entity) {
        return new MaintenanceRechercheDTO(
                entity.getIdMaintenance(),
                entity.getDateDebut(),
                entity.getDateFin(),
                entity.getDescription()
        );
    }
}
