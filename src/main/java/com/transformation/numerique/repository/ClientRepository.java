package com.transformation.numerique.repository;

import com.transformation.numerique.entity.Client;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ClientRepository {

    private final List<Client> clients = new ArrayList<>();


    public List<Client> findAll() {
        return clients;
    }


    public Client save(Client client) {
        clients.add(client);
        return client;
    }


    public Optional<Client> findById(int id) {
        return clients.stream()
                .filter(client -> client.getId() == id)
                .findFirst();
    }


    public Optional<Client> findByNif(String nif) {
        return clients.stream()
                .filter(client -> client.getNif() != null && client.getNif().equals(nif))
                .findFirst();
    }


    public Optional<Client> findByRaisonSociale(String raisonSociale) {
        return clients.stream()
                .filter(client -> client.getRaisonSociale() != null && client.getRaisonSociale().equalsIgnoreCase(raisonSociale))
                .findFirst();
    }
}