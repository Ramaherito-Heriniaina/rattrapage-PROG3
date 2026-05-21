package com.transformation.numerique.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Timesheet {
    private String id;
    private String consultantId;
    private String semaine;
    private StatutTimesheet statut;
    private LocalDateTime soumisLe;
    private List<LigneTimesheet> lignes = new ArrayList<>();

    public Timesheet() {}

    public Timesheet(String id, String consultantId, String semaine, StatutTimesheet statut, LocalDateTime soumisLe, List<LigneTimesheet> lignes) {
        this.id = id;
        this.consultantId = consultantId;
        this.semaine = semaine;
        this.statut = statut;
        this.soumisLe = soumisLe;
        this.lignes = lignes;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getConsultantId() {
        return consultantId;
    }

    public void setConsultantId(String consultantId) {
        this.consultantId = consultantId;
    }

    public String getSemaine() {
        return semaine;
    }

    public void setSemaine(String semaine) {
        this.semaine = semaine;
    }

    public StatutTimesheet getStatut() {
        return statut;
    }

    public void setStatut(StatutTimesheet statut) {
        this.statut = statut;
    }

    public LocalDateTime getSoumisLe() {
        return soumisLe;
    }

    public void setSoumisLe(LocalDateTime soumisLe) {
        this.soumisLe = soumisLe;
    }

    public List<LigneTimesheet> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneTimesheet> lignes) {
        this.lignes = lignes;
    }
}
