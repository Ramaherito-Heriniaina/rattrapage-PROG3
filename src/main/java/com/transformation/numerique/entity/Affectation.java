package com.transformation.numerique.entity;

import java.math.BigDecimal;

public class Affectation {

    private Mission mission;
    private Consultant consultant;
    private BigDecimal tjmNegocie;
    private int joursPrevus;

    public Affectation() {}

    public Affectation(Mission mission, Consultant consultant, BigDecimal tjmNegocie, int joursPrevus) {
        this.mission = mission;
        this.consultant = consultant;
        this.tjmNegocie = tjmNegocie;
        this.joursPrevus = joursPrevus;
    }

    public Mission getMission() {
        return mission;
    }

    public void setMission(Mission mission) {
        this.mission = mission;
    }

    public Consultant getConsultant() {
        return consultant;
    }

    public void setConsultant(Consultant consultant) {
        this.consultant = consultant;
    }

    public BigDecimal getTjmNegocie() {
        return tjmNegocie;
    }

    public void setTjmNegocie(BigDecimal tjmNegocie) {
        this.tjmNegocie = tjmNegocie;
    }

    public int getJoursPrevus() {
        return joursPrevus;
    }

    public void setJoursPrevus(int joursPrevus) {
        this.joursPrevus = joursPrevus;
    }
}