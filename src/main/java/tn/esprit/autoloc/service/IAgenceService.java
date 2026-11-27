package tn.esprit.autoloc.service;


import tn.esprit.autoloc.domain.Agence;

import java.util.List;
import java.util.Optional;

public interface IAgenceService {

    Agence ajouterAgence(Agence agence);

    List<Agence> afficherToutesLesAgences();

    Optional<Agence> afficherAgenceParId(Long id);

    Agence modifierAgence(Agence agence);

    void supprimerAgence(Long id);

    // Scénario 4
    List<Agence> rechercherParVille(String ville);

    // Scénario 7
    List<Agence> rechercherNomTerminant(String texte);

}
