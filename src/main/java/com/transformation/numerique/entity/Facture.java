package com.transformation.numerique.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Facture {
    private String id;
    private String numero;
    private String missionId; // Clé étrangère
    private String periode;
    private LocalDate dateEmission;
    private String statut;

    public Facture() {}

    public Facture(String id, String numero, String missionId, String periode, LocalDate dateEmission, String statut) {
        this.id = id;
        this.numero = numero;
        this.missionId = missionId;
        this.periode = periode;
        this.dateEmission = dateEmission;
        this.statut = statut;
    }


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getMissionId() { return missionId; }
    public void setMissionId(String missionId) { this.missionId = missionId; }

    public String getPeriode() { return periode; }
    public void setPeriode(String periode) { this.periode = periode; }

    public LocalDate getDateEmission() { return dateEmission; }
    public void setDateEmission(LocalDate dateEmission) { this.dateEmission = dateEmission; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public void setMontantTotal(BigDecimal montantTotal) {

    }
}