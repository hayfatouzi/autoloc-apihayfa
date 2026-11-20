package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Equipement;

import java.util.List;
import java.util.Optional;

public interface IEquipementService {

    Equipement ajouterEquipement(Equipement equipement);

    List<Equipement> afficherTousLesEquipements();

    Optional<Equipement> afficherEquipementParId(Long id);

    Equipement modifierEquipement(Equipement equipement);

    void supprimerEquipement(Long id);
}