package com.transformation.numerique.repository;

import com.transformation.numerique.config.DataSource;
import com.transformation.numerique.entity.Client;
import org.springframework.stereotype.Repository;

import java.sql.*;

@Repository
public class ClientRepository {
    private final DataSource dataSource = new DataSource();

    public void save(Client c) {
        String sql = "INSERT INTO clients (id, raison_sociale, secteur, email_contact) VALUES (?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, c.getId());
            stmt.setString(2, c.getRaisonSociale());
            stmt.setString(3, c.getSecteur());
            stmt.setString(4, c.getEmailContact());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur insertion client", e);
        }
    }
}