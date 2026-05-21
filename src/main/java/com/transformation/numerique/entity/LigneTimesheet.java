package com.transformation.numerique.entity;

import java.time.LocalDate;

public class LigneTimesheet {
    private String id;
    private String timesheetId;
    private LocalDate date;
    private String missionId;
    private double fractionJour;

    public LigneTimesheet() {}

    public LigneTimesheet(String id, String timesheetId, LocalDate date, String missionId, double fractionJour) {
        this.id = id;
        this.timesheetId = timesheetId;
        this.date = date;
        this.missionId = missionId;
        this.fractionJour = fractionJour;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTimesheetId() {
        return timesheetId;
    }

    public void setTimesheetId(String timesheetId) {
        this.timesheetId = timesheetId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getMissionId() {
        return missionId;
    }

    public void setMissionId(String missionId) {
        this.missionId = missionId;
    }

    public double getFractionJour() {
        return fractionJour;
    }

    public void setFractionJour(double fractionJour) {
        this.fractionJour = fractionJour;
    }
}
