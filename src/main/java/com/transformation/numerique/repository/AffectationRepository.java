package com.transformation.numerique.repository;

import com.transformation.numerique.config.DataSource;
import com.transformation.numerique.entity.*;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AffectationRepository {
    private final DataSource dataSource = new DataSource();

    public Affectation save(Affectation a) {
        String sql = "INSERT INTO affectations (id, mission_id, consultant_id, tjm, jours_prevus) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, a.getId());
            stmt.setString(2, a.getMission().getId());
            stmt.setString(3, a.getConsultant().getId());
            stmt.setBigDecimal(4, a.getTjmNegocie());
            stmt.setInt(5, a.getJoursPrevus());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur insertion affectation", e);
        }
        return a;
    }

    public List<Affectation> findByMissionId(String missionId) {
        List<Affectation> list = new ArrayList<>();

        String sql = "SELECT a.*, c.grade FROM affectations a " +
                "JOIN consultants c ON a.consultant_id = c.id " +
                "WHERE a.mission_id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, missionId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Affectation a = new Affectation();
                a.setId(rs.getString("id"));

                Consultant c = new Consultant();
                c.setId(rs.getString("consultant_id"));

                c.setGrade(String.valueOf(Grade.valueOf(rs.getString("grade"))));

                a.setConsultant(c);
                a.setTjmNegocie(rs.getBigDecimal("tjm_negocie"));
                a.setJoursPrevus(rs.getInt("jours_prevus"));

                list.add(a);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des affectations", e);
        }
        return list;
    }

    public BigDecimal findTjmByMissionAndConsultant(String missionId, String consultantId) {
        String sql = "SELECT tjm FROM affectations WHERE mission_id = ? AND consultant_id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, missionId);
            stmt.setString(2, consultantId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getBigDecimal("tjm_negocie");
        } catch (SQLException e) { throw new RuntimeException("Erreur TJM", e); }
        return BigDecimal.ZERO;
    }
}