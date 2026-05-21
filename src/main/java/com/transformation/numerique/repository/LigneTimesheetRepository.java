package com.transformation.numerique.repository;

import com.transformation.numerique.config.DataSource;
import com.transformation.numerique.entity.*;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class LigneTimesheetRepository {
    private final DataSource dataSource = new DataSource();

    public BigDecimal getSommeFractionParJour(String consultantId, LocalDate date) {
        String sql = "SELECT SUM(l.fraction_jour) FROM lignes_timesheet l JOIN timesheets t ON l.timesheet_id = t.id WHERE t.consultant_id = ? AND l.date = ?";
        try (Connection conn = dataSource.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, consultantId);
            stmt.setDate(2, Date.valueOf(date));
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getBigDecimal(1) != null ? rs.getBigDecimal(1) : BigDecimal.ZERO;
        } catch (SQLException e) { return BigDecimal.ZERO; }
        return BigDecimal.ZERO;
    }

    public void save(LigneTimesheet l) {
        String sql = "INSERT INTO lignes_timesheet (timesheet_id, mission_id, date, fraction_jour) VALUES (?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, l.getTimesheetId());
            stmt.setString(2, l.getMissionId());
            stmt.setDate(3, Date.valueOf(l.getDate()));
            stmt.setBigDecimal(4, l.getFractionJour());
            stmt.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public void updateStatut(Timesheet ts) {
        String sql = "UPDATE timesheets SET statut = ? WHERE id = ?";
        try (Connection conn = dataSource.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, ts.getStatut());
            stmt.setString(2, ts.getId());
            stmt.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public List<LigneTimesheet> findValideesByMission(String missionId) {
        List<LigneTimesheet> list = new ArrayList<>();
        String sql = "SELECT l.* FROM lignes_timesheet l JOIN timesheets t ON l.timesheet_id = t.id WHERE l.mission_id = ? AND t.statut = 'VALIDATED'";
        try (Connection conn = dataSource.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, missionId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                LigneTimesheet l = new LigneTimesheet();
                l.setTimesheetId(rs.getString("timesheet_id"));
                l.setFractionJour(rs.getBigDecimal("fraction_jour"));
                l.setMissionId(rs.getString("mission_id"));
                list.add(l);
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return list;
    }

    public void update(Timesheet ts) {}
    public BigDecimal getChargeConsultantSemaine(String consultantId, String semaine) { return BigDecimal.ZERO; }
}