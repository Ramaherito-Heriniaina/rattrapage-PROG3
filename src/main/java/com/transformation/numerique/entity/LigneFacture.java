package com.transformation.numerique.entity;

public class LigneFacture {
    private String factureId;
    private String consultantId;
    private int joursFactures;
    private int tjm;
    private long sousTotal;

    public LigneFacture() {}

    public LigneFacture(String factureId, String consultantId, int joursFactures, int tjm, long sousTotal) {
        this.factureId = factureId;
        this.consultantId = consultantId;
        this.joursFactures = joursFactures;
        this.tjm = tjm;
        this.sousTotal = sousTotal;
    }

    // Getters et Setters
    public String getFactureId() { return factureId; }
    public void setFactureId(String factureId) { this.factureId = factureId; }

    public String getConsultantId() { return consultantId; }
    public void setConsultantId(String consultantId) { this.consultantId = consultantId; }

    public int getJoursFactures() { return joursFactures; }
    public void setJoursFactures(int joursFactures) { this.joursFactures = joursFactures; }

    public int getTjm() { return tjm; }
    public void setTjm(int tjm) { this.tjm = tjm; }

    public long getSousTotal() { return sousTotal; }
    public void setSousTotal(long sousTotal) { this.sousTotal = sousTotal; }
}