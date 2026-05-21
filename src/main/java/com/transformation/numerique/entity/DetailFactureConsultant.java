package com.transformation.numerique.entity;

import java.math.BigDecimal;

public class DetailFactureConsultant {
    private String consultantId;
    private double joursValides;
    private BigDecimal tjmNegocie;
    private BigDecimal sousTotalHT;

    public DetailFactureConsultant(String consultantId, double joursValides, BigDecimal tjmNegocie) {
        this.consultantId = consultantId;
        this.joursValides = joursValides;
        this.tjmNegocie = tjmNegocie;
        this.sousTotalHT = tjmNegocie.multiply(BigDecimal.valueOf(joursValides));
    }

    public String getConsultantId() {
        return consultantId;
    }

    public void setConsultantId(String consultantId) {
        this.consultantId = consultantId;
    }

    public double getJoursValides() {
        return joursValides;
    }

    public void setJoursValides(double joursValides) {
        this.joursValides = joursValides;
    }

    public BigDecimal getTjmNegocie() {
        return tjmNegocie;
    }

    public void setTjmNegocie(BigDecimal tjmNegocie) {
        this.tjmNegocie = tjmNegocie;
    }

    public BigDecimal getSousTotalHT() {
        return sousTotalHT;
    }

    public void setSousTotalHT(BigDecimal sousTotalHT) {
        this.sousTotalHT = sousTotalHT;
    }
}