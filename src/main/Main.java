package mg.hei.garage;

import mg.hei.garage.db.DBConnection;
import mg.hei.garage.repository.StatistiqueRepository;

import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {
        var connection = new DBConnection().getConnection();
        StatistiqueRepository repo = new StatistiqueRepository(connection);

        System.out.println("=== Pièces vendues par marque ===");
        Map<String, Integer> parMarque = repo.getPiecesVenduesParMarque();
        parMarque.forEach((marque, nbre) -> System.out.println(marque + ": " + nbre));

        System.out.println("\n=== Pièces vendues par modèle ===");
        Map<String, Integer> parModele = repo.getPiecesVenduesParModele();
        parModele.forEach((modele, nbre) -> System.out.println(modele + ": " + nbre));

        System.out.println("\n=== Prix total des pièces KIA ===");
        double totalKIA = repo.getPrixTotalKIA();
        System.out.println("Total KIA: " + totalKIA + " €");

        connection.close();
    }
}