package com.transformation.numerique.entity;

import java.time.LocalDateTime;

public class Timesheet {
    private String id;
    private String consultantId;
    private String semaine;
    private String statut;
    private LocalDateTime soumisLe;

    public Timesheet() {}

    public Timesheet(String id, String consultantId, String semaine, String statut, LocalDateTime soumisLe) {
        this.id = id;
        this.consultantId = consultantId;
        this.semaine = semaine;
        this.statut = statut;
        this.soumisLe = soumisLe;
    }


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getConsultantId() { return consultantId; }
    public void setConsultantId(String consultantId) { this.consultantId = consultantId; }

    public String getSemaine() { return semaine; }
    public void setSemaine(String semaine) { this.semaine = semaine; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public LocalDateTime getSoumisLe() { return soumisLe; }
    public void setSoumisLe(LocalDateTime soumisLe) { this.soumisLe = soumisLe; }
}