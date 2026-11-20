
package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;

import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Equipement;

import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EquipementRepository;

import java.util.List;
import java.util.Optional;

@Service
public class VehiculeServiceImpl implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;

    public VehiculeServiceImpl(
            VehiculeRepository vehiculeRepository,
            AgenceRepository agenceRepository,
            EquipementRepository equipementRepository) {

        this.vehiculeRepository = vehiculeRepository;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
    }

    // Ajouter un véhicule
    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    // Afficher tous les véhicules
    @Override
    public List<Vehicule> afficherTousLesVehicules() {
        return vehiculeRepository.findAll();
    }

    // Afficher un véhicule par ID
    @Override
    public Optional<Vehicule> afficherVehiculeParId(Long id) {
        return vehiculeRepository.findById(id);
    }

    // Modifier un véhicule
    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    // Supprimer un véhicule
    @Override
    public void supprimerVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    // Affecter un véhicule à une agence
    @Override
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Agence agence = agenceRepository.findById(idAgence).orElse(null);

        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    // Affecter un équipement à un véhicule
    @Override
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);

        vehicule.getEquipements().add(equipement);

        return vehiculeRepository.save(vehicule);
    }

    // Désaffecter un équipement d'un véhicule
    @Override
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);

        vehicule.getEquipements().remove(equipement);

        return vehiculeRepository.save(vehicule);
    }
}
