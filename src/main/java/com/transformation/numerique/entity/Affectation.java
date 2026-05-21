package com.transformation.numerique.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Affectation {

    private String id;
    private Mission mission;
    private Consultant consultant;
    private BigDecimal tjmNegocie;
    private int joursPrevus;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String statut;

    public Affectation() {}

    public Affectation(String id, Mission mission, Consultant consultant, BigDecimal tjmNegocie, int joursPrevus, LocalDate dateDebut, LocalDate dateFin, String statut) {
        this.id = id;
        this.mission = mission;
        this.consultant = consultant;
        this.tjmNegocie = tjmNegocie;
        this.joursPrevus = joursPrevus;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.statut = statut;
    }

    public Affectation(String s, String s1, String s2, BigDecimal bigDecimal, int i) {
    }


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Mission getMission() { return mission; }
    public void setMission(Mission mission) { this.mission = mission; }

    public Consultant getConsultant() { return consultant; }
    public void setConsultant(Consultant consultant) { this.consultant = consultant; }

    public BigDecimal getTjmNegocie() { return tjmNegocie; }
    public int getJoursPrevus() { return joursPrevus; }
    public void setJoursPrevus(int joursPrevus) { this.joursPrevus = joursPrevus; }
    public void setTjmNegocie(BigDecimal tjmNegocie) { this.tjmNegocie = tjmNegocie; }

    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }


}