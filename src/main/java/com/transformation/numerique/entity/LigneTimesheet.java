package com.transformation.numerique.entity;

import java.time.LocalDate;
import java.math.BigDecimal;

public class LigneTimesheet {
    private String timesheetId;
    private LocalDate date;
    private String missionId;
    private BigDecimal fractionJour;

    public LigneTimesheet() {}

    public LigneTimesheet(String timesheetId, LocalDate date, String missionId, BigDecimal fractionJour) {
        this.timesheetId = timesheetId;
        this.date = date;
        this.missionId = missionId;
        this.fractionJour = fractionJour;
    }

    public String getTimesheetId() { return timesheetId; }
    public void setTimesheetId(String timesheetId) { this.timesheetId = timesheetId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getMissionId() { return missionId; }
    public void setMissionId(String missionId) { this.missionId = missionId; }

    public BigDecimal getFractionJour() { return fractionJour; }
    public void setFractionJour(BigDecimal fractionJour) { this.fractionJour = fractionJour; }

    public String getConsultantId() {
            return null;
    }
}