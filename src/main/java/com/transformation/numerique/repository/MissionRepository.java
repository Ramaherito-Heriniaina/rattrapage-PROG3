package com.transformation.numerique.repository;

import com.transformation.numerique.config.DataSource;
import com.transformation.numerique.entity.Mission;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.Optional;

@Repository
public class MissionRepository {
    private final DataSource dataSource = new DataSource();

    public void save(Mission m) {
        String sql = "INSERT INTO missions (id, description, client_id, date_debut, date_fin) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, m.getId());
            stmt.setString(2, m.getDescription());
            stmt.setString(3, m.getClientId());
            stmt.setDate(4, Date.valueOf(m.getDateDebut()));
            stmt.setDate(5, m.getDateFin() != null ? Date.valueOf(m.getDateFin()) : null);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur insertion mission", e);
        }
    }

    public Optional<Mission> findById(String id) {
        String sql = "SELECT * FROM missions WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Mission m = new Mission();
                m.setId(rs.getString("id"));
                m.setDescription(rs.getString("description"));
                m.setClientId(rs.getString("client_id"));
                return Optional.of(m);
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return Optional.empty();
    }
}