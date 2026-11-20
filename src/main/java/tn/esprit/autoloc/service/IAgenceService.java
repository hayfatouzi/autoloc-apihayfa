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
}