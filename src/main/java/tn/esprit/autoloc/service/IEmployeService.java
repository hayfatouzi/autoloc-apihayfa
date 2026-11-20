package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Employe;

import java.util.List;
import java.util.Optional;

public interface IEmployeService {

    Employe ajouterEmploye(Employe employe);

    List<Employe> afficherTousLesEmployes();

    Optional<Employe> afficherEmployeParId(Long id);

    Employe modifierEmploye(Employe employe);

    void supprimerEmploye(Long id);

    Employe desaffecterEmploye(Long idEmploye);
    
    Employe affecterEmploye(Long idEmploye, Long idAgence);
}