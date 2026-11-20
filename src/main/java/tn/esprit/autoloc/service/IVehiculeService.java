package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;
import java.util.Optional;

public interface IVehiculeService {

    Vehicule ajouterVehicule(Vehicule vehicule);

    List<Vehicule> afficherTousLesVehicules();

    Optional<Vehicule> afficherVehiculeParId(Long id);

    Vehicule modifierVehicule(Vehicule vehicule);

    void supprimerVehicule(Long id);

    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}