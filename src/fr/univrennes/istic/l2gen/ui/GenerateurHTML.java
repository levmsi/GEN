package fr.univrennes.istic.l2gen.ui;

import fr.univrennes.istic.l2gen.dvf.ExtracteurDATA.Transaction;
import java.awt.Desktop;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class GenerateurHTML {

    public static void genererEtOuvrirHTML(List<Transaction> transactions, String titreFiltre) {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n<html lang='fr'>\n<head>\n");
        html.append("    <meta charset='UTF-8'>\n");
        html.append("    <style>\n");
        html.append("        body { font-family: 'Segoe UI', sans-serif; background: #f0f2f5; padding: 40px; text-align: center; }\n");
        html.append("        .card { background: white; padding: 30px; border-radius: 15px; \n");
        html.append("                box-shadow: 0 10px 25px rgba(0,0,0,0.1); display: inline-block; }\n");
        html.append("        h1 { color: #1a73e8; margin-bottom: 5px; }\n");
        html.append("        .count { color: #5f6368; font-size: 1.1em; margin-bottom: 20px; }\n");
        html.append("        .graph-box { background: #ffffff; border: 1px solid #e0e0e0; border-radius: 8px; padding: 20px; }\n");
        html.append("    </style>\n</head>\n<body>\n");

        html.append("<div class='card'>\n");
        html.append("    <h1>").append(titreFiltre).append("</h1>\n");
        html.append("    <p class='count'>Analyse sur ").append(transactions.size()).append(" biens trouvés</p>\n");

        // --- AFFICHAGE DU CAMEMBERT SEULEMENT ---
        html.append("    <div class='graph-box'>\n");
        html.append(GenerateurSVG.genererCodeSVGCamembert(transactions));
        html.append("    </div>\n");

        html.append("    <p style='margin-top:20px; font-size:0.8em; color:#999;'>Généré par le moteur géométrique L2-GEN</p>\n");
        html.append("</div>\n</body>\n</html>");

        try {
            Path chemin = Paths.get("visualisation.html");
            Files.writeString(chemin, html.toString());
            
            File fichier = chemin.toFile();
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(fichier.toURI());
            } else {
                System.out.println("Fichier généré : " + fichier.getAbsolutePath());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ==========================================
    // TEST AUTONOME
    // ==========================================
    public static void main(String[] args) {
        List<Transaction> testData = new ArrayList<>();
        
        // Ajout de données fictives pour le test
        for(int i=0; i<10; i++) testData.add(creerFake("Maison"));
        for(int i=0; i<15; i++) testData.add(creerFake("Appartement"));
        for(int i=0; i<5; i++)  testData.add(creerFake("Dépendance"));
        for(int i=0; i<2; i++)  testData.add(creerFake("Local"));

        genererEtOuvrirHTML(testData, "Répartition Immobilière 2024");
    }

    private static Transaction creerFake(String type) {
        Transaction t = new Transaction();
        t.typeLocal = type;
        t.valeurFonciere = "200000,00";
        t.commune = "Rennes";
        return t;
    }
}