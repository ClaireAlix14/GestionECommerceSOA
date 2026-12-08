package fr.insa.clientManagementMS.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import fr.insa.clientManagementMS.model.Client;

@RestController
public class ClientRessource {
	
	// Simulation de la base de données en mémoire
    private static Map<Integer, Client> clientsDB = new HashMap<>();

    // Initialisation avec quelques données
    static {
        clientsDB.put(1, new Client(1, "John Doe", "john.doe@email.com", "1 place de la Republique", "0689457896"));
        clientsDB.put(2, new Client(2, "Jane Smith", "jane.smith@email.com", "10 rue des Lilas", "0612345678"));
    }

    @GetMapping("/clients/count")
    public int clientsNumber() {
        return clientsDB.size();
    }
    
    @GetMapping(value = "/clients", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Client> getAllClients() {
        return new ArrayList<>(clientsDB.values());
    }
    
    // Récupérer un client par id
    @GetMapping(value = "/clients/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Client infosClient(@PathVariable int id) {
        Client client = clientsDB.get(id);
        return client;
    }
    
    @GetMapping(value = "/clients/{id}", produces = MediaType.APPLICATION_XML_VALUE)
    public Client xmlInfosClient(@PathVariable int id) {
        Client client = clientsDB.get(id);
        return client;
    }
		
    // Ajouter un nouveau client
    @PostMapping(value = "/clients", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Client addClient(@RequestBody Client newClient) {
        clientsDB.put(newClient.getId(), newClient);
        return newClient;
    }
		
    // Update un client
    @PutMapping(value = "/clients/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Client updateClient(@PathVariable int id, @RequestBody Client updatedClient) {
        updatedClient.setId(id);
        clientsDB.put(id, updatedClient);
        return updatedClient;
    }
    
    // Supprimer un client
    @DeleteMapping(value = "/clients/{id}")
    public void deleteClient(@PathVariable int id) {
        clientsDB.remove(id);
    }
}
