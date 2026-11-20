
package tn.esprit.autoloc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientDTO;
import tn.esprit.autoloc.mapper.ClientMapper;
import tn.esprit.autoloc.service.IClientService;

import java.util.List;

@RestController
@RequestMapping("/client")
public class ClientRestController {

    private final IClientService clientService;
    private final ClientMapper clientMapper;

    public ClientRestController(
            IClientService clientService,
            ClientMapper clientMapper) {
        this.clientService = clientService;
        this.clientMapper = clientMapper;
    }

    @GetMapping("/retrieve-all-clients")
    public List<ClientDTO> getClients() {
        return clientService.afficherTousLesClients()
                .stream()
                .map(clientMapper::toDto)
                .toList();
    }

    @GetMapping("/retrieve-client/{id}")
    public ResponseEntity<ClientDTO> retrieveClient(
            @PathVariable Long id) {

        return clientService.afficherClientParId(id)
                .map(clientMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() ->
                        ResponseEntity.notFound().build());
    }

    @PostMapping("/add-client")
    public ClientDTO addClient(
            @RequestBody ClientDTO dto) {

        Client client = clientMapper.toEntity(dto);
        Client saved = clientService.ajouterClient(client);

        return clientMapper.toDto(saved);
    }

    @PutMapping("/modify-client")
    public ClientDTO modifyClient(
            @RequestBody ClientDTO dto) {

        Client client = clientMapper.toEntity(dto);
        Client updated = clientService.modifierClient(client);

        return clientMapper.toDto(updated);
    }

    @DeleteMapping("/remove-client/{id}")
    public void removeClient(@PathVariable Long id) {
        clientService.supprimerClient(id);
    }
}
