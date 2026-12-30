package org.example.dao;

import org.example.bd.BaseDeDonnees;
import org.example.modele.Lien;

import java.sql.*;
import java.util.Optional;


// Accès aux données de la table liens : tout le SQL des liens est ici
public class LienDao {

    private final BaseDeDonnees bd;

    // Injection de dépendance : la base de données est reçue de l'extérieur
    public LienDao(BaseDeDonnees bd) {
        this.bd = bd;
    }

    // Enregistre un nouveau lien et lui attribue l'id généré par la base
    public Lien inserer(Lien lien) {
        String sql = "INSERT INTO liens (code, url_originale, nb_clics, date_creation) VALUES (?, ?, ?, ?)";

        try (Connection conn = bd.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, lien.getCode());
            ps.setString(2, lien.getUrlOriginale());
            ps.setInt(3, lien.getNbClics());
            ps.setTimestamp(4, Timestamp.valueOf(lien.getDateCreation()));

            ps.executeUpdate();

            // Lire l'id générer et on le met dans l'objet
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) lien.setId(rs.getLong(1));
            }
            return lien;
        } catch (SQLException e) {
            throw new RuntimeException("Ajout du lien est impossible", e);
        }

    }

    // Cherche un lien par son code court. Retourne vide si le code n'existe pas
    public Optional<Lien> trouverParCode(String code) {
        String sql = "SELECT id, code, url_originale, nb_clics, date_creation FROM liens WHERE code = ?";

        try (Connection conn = bd.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, code);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Lien(
                            rs.getLong("id"),
                            rs.getString("code"),
                            rs.getString("url_originale"),
                            rs.getInt("nb_clics"),
                            rs.getTimestamp("date_creation").toLocalDateTime()
                    ));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Impossible de chercher le lien", e);
        }

    }

    // Ajoute 1 au compteur de clics, directement dans la base
    public void incrementerClics(String code) {
        String sql = "UPDATE liens SET nb_clics = nb_clics + 1 WHERE code = ?";

        try (Connection conn = bd.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, code);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Incrémentation est impossible", e);
        }
    }



}
