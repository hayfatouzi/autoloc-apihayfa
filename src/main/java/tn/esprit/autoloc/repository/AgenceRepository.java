package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;
import java.util.List;

public interface AgenceRepository
        extends JpaRepository<Agence, Long> {

    // Scénario 4
    List<Agence> findByVille(String ville);

    // Scénario 7
    List<Agence> findByNomEndingWith(String texte);
}