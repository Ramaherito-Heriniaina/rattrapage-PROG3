package com.transformation.numerique.entity;

import java.time.LocalDate;

public class Mission {
    private String id;           // Correspond à 'id' (VARCHAR)
    private String description;  // Correspond à 'description' (VARCHAR)
    private String clientId;     // Correspond à 'client_id' (VARCHAR)
    private LocalDate dateDebut; // Correspond à 'date_debut' (DATE)
    private LocalDate dateFin;   // Correspond à 'date_fin' (DATE)

    public Mission() {}

    public Mission(String id, String description, String clientId, LocalDate dateDebut, LocalDate dateFin) {
        this.id = id;
        this.description = description;
        this.clientId = clientId;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }

    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
}