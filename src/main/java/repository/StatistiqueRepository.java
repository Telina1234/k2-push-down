package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

public class StatistiqueRepository {
    private final Connection connection;

    public StatistiqueRepository(Connection connection) {
        this.connection = connection;
    }

    public Map<String, Integer> getPiecesVenduesParMarque() throws Exception {
        String sql = """
            SELECT mv.marque, SUM(v.quantite) AS nbrePiece
            FROM Vente v
            JOIN Piece_auto pa ON v.id_piece_auto = pa.id
            JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id
            GROUP BY mv.marque
        """;
        Map<String, Integer> result = new HashMap<>();
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.put(rs.getString("marque"), rs.getInt("nbrePiece"));
            }
        }
        return result;
    }

    public Map<String, Integer> getPiecesVenduesParModele() throws Exception {
        String sql = """
            SELECT mv.modele, SUM(v.quantite) AS nbrePiece
            FROM Vente v
            JOIN Piece_auto pa ON v.id_piece_auto = pa.id
            JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id
            GROUP BY mv.modele
        """;
        Map<String, Integer> result = new HashMap<>();
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.put(rs.getString("modele"), rs.getInt("nbrePiece"));
            }
        }
        return result;
    }

    public double getPrixTotalKIA() throws Exception {
        String sql = """
            SELECT SUM(v.quantite * pa.prix) AS total
            FROM Vente v
            JOIN Piece_auto pa ON v.id_piece_auto = pa.id
            JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id
            WHERE mv.marque = 'KIA'
        """;
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getDouble("total");
            }
        }
        return 0;
    }
}