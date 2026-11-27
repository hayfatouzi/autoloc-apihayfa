
package tn.esprit.autoloc.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.dto.AgenceDTO;
import tn.esprit.autoloc.mapper.AgenceMapper;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/agence")
public class AgenceRestController {

    private final IAgenceService agenceService;
    private final AgenceMapper agenceMapper;

    public AgenceRestController(
            IAgenceService agenceService,
            AgenceMapper agenceMapper) {
        this.agenceService = agenceService;
        this.agenceMapper = agenceMapper;
    }

    // Afficher toutes les agences
    @GetMapping("/retrieve-all-agences")
    public List<AgenceDTO> getAgences() {
        return agenceService.afficherToutesLesAgences()
                .stream()
                .map(agenceMapper::toDto)
                .toList();
    }

    // Afficher une agence par ID
    @GetMapping("/retrieve-agence/{id}")
    public ResponseEntity<AgenceDTO> retrieveAgence(
            @PathVariable Long id) {

        return agenceService.afficherAgenceParId(id)
                .map(agenceMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() ->
                        ResponseEntity.notFound().build());
    }

    // Ajouter une agence
    @PostMapping("/add-agence")
    public AgenceDTO addAgence(
            @RequestBody AgenceDTO dto) {

        Agence agence = agenceMapper.toEntity(dto);
        Agence saved = agenceService.ajouterAgence(agence);

        return agenceMapper.toDto(saved);
    }

    // Modifier une agence

    @PutMapping("/modify-agence")
    public ResponseEntity<AgenceDTO> modifyAgence(
            @RequestBody AgenceDTO dto) {

        if (dto.getIdAgence() == null) {
            return ResponseEntity.badRequest().build();
        }

        return agenceService.afficherAgenceParId(dto.getIdAgence())
                .map(agence -> {
                    agenceMapper.updateEntityFromDto(dto, agence);

                    Agence updated = agenceService.modifierAgence(agence);

                    return ResponseEntity.ok(
                            agenceMapper.toDto(updated)
                    );
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    // Supprimer une agence
    @DeleteMapping("/remove-agence/{id}")
    public void removeAgence(@PathVariable Long id) {
        agenceService.supprimerAgence(id);
    }

    // Scénario 4
    @GetMapping("/rechercher-par-ville/{ville}")
    public List<AgenceDTO> rechercherParVille(@PathVariable String ville) {
        return agenceService.rechercherParVille(ville).stream().map(agenceMapper::toDto).toList();
    }

    // Scénario 7
    @GetMapping("/nom-termine-par/{texte}")
    public List<AgenceDTO> rechercherNomTerminant(@PathVariable String texte) {
        return agenceService.rechercherNomTerminant(texte).stream().map(agenceMapper::toDto).toList();
    }

}
