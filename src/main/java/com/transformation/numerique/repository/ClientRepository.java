package com.transformation.numerique.repository;

import com.transformation.numerique.entity.Client;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ClientRepository {

    private final List<Client> clients = new ArrayList<>();

    // Récupérer tous les clients
    public List<Client> findAll() {
        return clients;
    }

    // Sauvegarder ou ajouter un client
    public Client save(Client client) {
        clients.add(client);
        return client;
    }

    // Trouver un client par son ID
    public Optional<Client> findById(int id) {
        return clients.stream()
                .filter(client -> client.getId() == id)
                .findFirst();
    }

    // Trouver un client par son NIF (Numéro d'Identification Fiscale)
    public Optional<Client> findByNif(String nif) {
        return clients.stream()
                .filter(client -> client.getNif() != null && client.getNif().equals(nif))
                .findFirst();
    }

    // Trouver un client par sa Raison Sociale
    public Optional<Client> findByRaisonSociale(String raisonSociale) {
        return clients.stream()
                .filter(client -> client.getRaisonSociale() != null && client.getRaisonSociale().equalsIgnoreCase(raisonSociale))
                .findFirst();
    }
}