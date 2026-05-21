package com.transformation.numerique.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Facture {
    private String numeroUnique;
    private LocalDate dateEmission;
    private String clientNom;
    private String missionCode;
    private List<DetailFactureConsultant> detailsConsultants;
    private BigDecimal montantTotalHT;
    private StatutFacture statut;

    public Facture() {}

    public Facture(String numeroUnique, LocalDate dateEmission, String clientNom, String missionCode,
                   List<DetailFactureConsultant> detailsConsultants, BigDecimal montantTotalHT, StatutFacture statut) {
        this.numeroUnique = numeroUnique;
        this.dateEmission = dateEmission;
        this.clientNom = clientNom;
        this.missionCode = missionCode;
        this.detailsConsultants = detailsConsultants;
        this.montantTotalHT = montantTotalHT;
        this.statut = statut;
    }

    public String getNumeroUnique() {
        return numeroUnique;
    }

    public void setNumeroUnique(String numeroUnique) {
        this.numeroUnique = numeroUnique;
    }

    public LocalDate getDateEmission() {
        return dateEmission;
    }

    public void setDateEmission(LocalDate dateEmission) {
        this.dateEmission = dateEmission;
    }

    public String getClientNom() {
        return clientNom;
    }

    public void setClientNom(String clientNom) {
        this.clientNom = clientNom;
    }

    public String getMissionCode() {
        return missionCode;
    }

    public void setMissionCode(String missionCode) {
        this.missionCode = missionCode;
    }

    public List<DetailFactureConsultant> getDetailsConsultants() {
        return detailsConsultants;
    }

    public void setDetailsConsultants(List<DetailFactureConsultant> detailsConsultants) {
        this.detailsConsultants = detailsConsultants;
    }

    public BigDecimal getMontantTotalHT() {
        return montantTotalHT;
    }

    public void setMontantTotalHT(BigDecimal montantTotalHT) {
        this.montantTotalHT = montantTotalHT;
    }

    public StatutFacture getStatut() {
        return statut;
    }

    public void setStatut(StatutFacture statut) {
        this.statut = statut;
    }
}