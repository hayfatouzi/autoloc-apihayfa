package tn.esprit.autoloc.service;


import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.AgenceRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AgenceServiceImpl implements IAgenceService {

    private final AgenceRepository agenceRepository;

    public AgenceServiceImpl(AgenceRepository agenceRepository) {
        this.agenceRepository = agenceRepository;
    }

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public List<Agence> afficherToutesLesAgences() {
        return agenceRepository.findAll();
    }

    @Override
    public Optional<Agence> afficherAgenceParId(Long id) {
        return agenceRepository.findById(id);
    }

    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public void supprimerAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    // Scénario 4
    @Override
    public List<Agence> rechercherParVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    // Scénario 7
    @Override
    public List<Agence> rechercherNomTerminant(String texte) {
        return agenceRepository.findByNomEndingWith(texte);
    }

}
