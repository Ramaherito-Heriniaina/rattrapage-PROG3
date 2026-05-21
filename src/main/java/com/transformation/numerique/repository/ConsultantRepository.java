package com.transformation.numerique.repository;

import com.transformation.numerique.config.DataSource;
import com.transformation.numerique.entity.*;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.Optional;

@Repository
public class ConsultantRepository {
    private final DataSource dataSource = new DataSource();

    public Consultant save(Consultant c) {
        String sql = "INSERT INTO consultants (id, nom, grade, date_embauche) VALUES (?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, c.getId());
            stmt.setString(2, c.getNom());
            stmt.setString(3, c.getGrade());
            stmt.setDate(4, Date.valueOf(c.getDateEmbauche()));
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur insertion consultant", e);
        }
        return c;
    }

    public Optional<Consultant> findById(String id) {
        String sql = "SELECT * FROM consultants WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Consultant c = new Consultant();
                c.setId(rs.getString("id"));
                c.setNom(rs.getString("nom"));
                c.setGrade(String.valueOf(Grade.valueOf(rs.getString("grade"))));
                return Optional.of(c);
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return Optional.empty();
    }
}