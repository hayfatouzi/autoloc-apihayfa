
package tn.esprit.autoloc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;
import tn.esprit.autoloc.mapper.EmployeMapper;
import tn.esprit.autoloc.service.IEmployeService;

import java.util.List;

@RestController
@RequestMapping("/employe")
public class EmployeRestController {

    private final IEmployeService employeService;
    private final EmployeMapper employeMapper;

    public EmployeRestController(
            IEmployeService employeService,
            EmployeMapper employeMapper) {

        this.employeService = employeService;
        this.employeMapper = employeMapper;
    }

    // Afficher tous les employés
    @GetMapping("/retrieve-all-employes")
    public List<EmployeDTO> getEmployes() {

        return employeService.afficherTousLesEmployes()
                .stream()
                .map(employeMapper::toDto)
                .toList();
    }

    // Afficher un employé par ID
    @GetMapping("/retrieve-employe/{id}")
    public ResponseEntity<EmployeDTO> retrieveEmploye(
            @PathVariable Long id) {

        return employeService.afficherEmployeParId(id)
                .map(employeMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() ->
                        ResponseEntity.notFound().build());
    }

    // Ajouter un employé
    @PostMapping("/add-employe")
    public EmployeDTO addEmploye(
            @RequestBody EmployeDTO dto) {

        Employe employe = employeMapper.toEntity(dto);

        Employe saved = employeService.ajouterEmploye(employe);

        return employeMapper.toDto(saved);
    }

    // Modifier un employé
    @PutMapping("/modify-employe")
    public ResponseEntity<EmployeDTO> modifyEmploye(
            @RequestBody EmployeDTO dto) {

        if (dto.getIdEmploye() == null) {
            return ResponseEntity.badRequest().build();
        }

        return employeService
                .afficherEmployeParId(dto.getIdEmploye())
                .map(employe -> {

                    employeMapper.updateEntityFromDto(
                            dto, employe
                    );

                    Employe updated =
                            employeService.modifierEmploye(employe);

                    return ResponseEntity.ok(
                            employeMapper.toDto(updated)
                    );
                })
                .orElseGet(() ->
                        ResponseEntity.notFound().build());
    }

    // Supprimer un employé
    @DeleteMapping("/remove-employe/{id}")
    public void removeEmploye(
            @PathVariable Long id) {

        employeService.supprimerEmploye(id);
    }

    // Désaffecter un employé de son agence
    @PutMapping("/desaffecter-employe/{idEmploye}")
    public EmployeDTO desaffecterEmploye(
            @PathVariable Long idEmploye) {

        Employe employe =
                employeService.desaffecterEmploye(idEmploye);

        return employeMapper.toDto(employe);
    }

    // Affecter un employé à une agence
    @PutMapping("/affecter-employe/{idEmploye}/{idAgence}")
    public EmployeDTO affecterEmploye(
            @PathVariable Long idEmploye,
            @PathVariable Long idAgence) {

        Employe employe =
                employeService.affecterEmploye(
                        idEmploye, idAgence
                );

        return employeMapper.toDto(employe);
    }
}
