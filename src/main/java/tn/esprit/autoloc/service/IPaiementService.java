package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Paiement;

import java.util.List;
import java.util.Optional;

public interface IPaiementService {

    Paiement ajouterPaiement(Paiement paiement);

    List<Paiement> afficherTousLesPaiements();

    Optional<Paiement> afficherPaiementParId(Long id);

    Paiement modifierPaiement(Paiement paiement);

    void supprimerPaiement(Long id);
}