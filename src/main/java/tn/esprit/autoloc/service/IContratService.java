package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Contrat;

import java.util.List;
import java.util.Optional;

public interface IContratService {

    Contrat ajouterContrat(Contrat contrat);

    List<Contrat> afficherTousLesContrats();

    Optional<Contrat> afficherContratParId(Long id);

    Contrat modifierContrat(Contrat contrat);

    void supprimerContrat(Long id);
}