package fr.univrennes.istic.l2gen.dvf;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExtracteurDATA {

    // Classe interne pour représenter une transaction immobilière
    public static class Transaction {
        public String dateMutation;
        public String natureMutation;
        public String valeurFonciere;
        public String commune;
        public String typeLocal;
        public String surfaceTerrain;

        @Override
        public String toString() {
            return String.format("Le %s : %s à %s (Valeur: %s €) - Type: %s, Terrain: %s m²",
                dateMutation, natureMutation, commune, valeurFonciere, 
                (typeLocal == null || typeLocal.isEmpty() ? "Non défini" : typeLocal), 
                (surfaceTerrain == null || surfaceTerrain.isEmpty() ? "0" : surfaceTerrain));
        }
    }

    /**
     * Lit le fichier txt et renvoie la liste des transactions
     */
    public static List<Transaction> chargerFichier(String cheminFichier) {
        List<Transaction> transactions = new ArrayList<>();
        System.out.println("Lecture du fichier en cours...");

        try (BufferedReader br = new BufferedReader(new FileReader(cheminFichier))) {
            String ligne;
            br.readLine(); // Ignorer l'en-tête

            int compteurLignes = 0;

            while ((ligne = br.readLine()) != null) {
                if (ligne.trim().isEmpty()) continue;

                String[] colonnes = ligne.split("\\|", -1);

                if (colonnes.length >= 43) {
                    Transaction t = new Transaction();
                    t.dateMutation = colonnes[8];
                    t.natureMutation = colonnes[9];
                    t.valeurFonciere = colonnes[10];
                    t.commune = colonnes[17];
                    t.typeLocal = colonnes[36];
                    t.surfaceTerrain = colonnes[42];

                    transactions.add(t);
                    compteurLignes++;
                }

                // Pour tester sans exploser la mémoire de l'ordinateur, on limite à 50 000 lignes
                // if (compteurLignes >= 50000) {
                //     System.out.println("Arrêt de la lecture après 50 000 lignes.");
                //     break; 
                // }
            }
            System.out.println("Fichier chargé avec succès ! (" + transactions.size() + " lignes)");

        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        }

        return transactions;
    }
}