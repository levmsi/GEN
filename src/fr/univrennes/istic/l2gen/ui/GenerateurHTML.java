package fr.univrennes.istic.l2gen.ui;

import fr.univrennes.istic.l2gen.dvf.ExtracteurDATA.Transaction;
import fr.univrennes.istic.l2gen.dvf.MoteurFiltres;
import fr.univrennes.istic.l2gen.visustats.DiagColonnes;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class GenerateurHTML {

    public static void genererEtOuvrirHTML(List<Transaction> transactions, String titreFiltre, String metriqueChoisie) {
        StringBuilder html = new StringBuilder();

        int nbBiens = transactions.size();
        double prixTotal = 0;
        double maxPrix = 0;
        double surfaceTotale = 0;

        for (Transaction t : transactions) {
            double prix = 0;
            double surface = 0;
            try {
                if (t.valeurFonciere != null && !t.valeurFonciere.trim().isEmpty()) 
                    prix = Double.parseDouble(t.valeurFonciere.replace(",", "."));
                if (t.surfaceTerrain != null && !t.surfaceTerrain.trim().isEmpty()) 
                    surface = Double.parseDouble(t.surfaceTerrain.replace(",", "."));
            } catch (NumberFormatException ignored) {}
            
            prixTotal += prix;
            surfaceTotale += surface;
            if (prix > maxPrix) maxPrix = prix;
        }

        long prixMoyen = nbBiens > 0 ? Math.round(prixTotal / nbBiens) : 0;
        long surfaceMoyenne = nbBiens > 0 ? Math.round(surfaceTotale / nbBiens) : 0;

        html.append("<!DOCTYPE html>\n<html lang='fr'>\n<head>\n");
        html.append("    <meta charset='UTF-8'>\n");
        html.append("    <style>\n");
        html.append("        :root { --primary: #2563eb; --bg: #f3f4f6; --text: #1f2937; --card-bg: #ffffff; }\n");
        html.append("        body { font-family: 'Segoe UI', system-ui, sans-serif; background: var(--bg); color: var(--text); padding: 20px; margin: 0; }\n");
        html.append("        .dashboard { max-width: 1200px; margin: 0 auto; }\n");
        html.append("        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; padding-bottom: 10px; border-bottom: 2px solid #e5e7eb; }\n");
        html.append("        .header h1 { color: var(--primary); margin: 0; font-size: 1.8em; }\n");
        html.append("        .kpi-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 15px; margin-bottom: 20px; }\n");
        html.append("        .kpi-card { background: var(--card-bg); padding: 15px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.05); border-left: 4px solid var(--primary); }\n");
        html.append("        .kpi-title { font-size: 0.8em; color: #6b7280; text-transform: uppercase; margin-bottom: 5px; }\n");
        html.append("        .kpi-value { font-size: 1.5em; font-weight: bold; color: var(--text); }\n");
        html.append("        .main-grid { display: grid; grid-template-columns: 2fr 1fr; gap: 20px; }\n");
        html.append("        .panel { background: var(--card-bg); padding: 20px; border-radius: 10px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }\n");
        html.append("        .panel h2 { margin-top: 0; font-size: 1.2em; border-bottom: 1px solid #e5e7eb; padding-bottom: 10px; }\n");
        html.append("    </style>\n</head>\n<body>\n");

        html.append("<div class='dashboard'>\n");
        html.append("    <div class='header'><div><h1>").append(titreFiltre).append("</h1></div></div>\n");

        html.append("    <div class='kpi-grid'>\n");
        html.append("        <div class='kpi-card'><div class='kpi-title'>Total Transactions</div><div class='kpi-value'>").append(nbBiens).append("</div></div>\n");
        html.append("        <div class='kpi-card'><div class='kpi-title'>Prix Moyen</div><div class='kpi-value'>").append(String.format("%,d €", prixMoyen)).append("</div></div>\n");
        html.append("        <div class='kpi-card'><div class='kpi-title'>Prix Max</div><div class='kpi-value'>").append(String.format("%,.0f €", maxPrix)).append("</div></div>\n");
        html.append("        <div class='kpi-card'><div class='kpi-title'>Surface Terrain Moy.</div><div class='kpi-value'>").append(surfaceMoyenne).append(" m²</div></div>\n");
        html.append("    </div>\n");

        html.append("    <div class='main-grid'>\n");
        html.append("        <div class='panel'>\n");
        html.append("            <h2>").append(metriqueChoisie).append("</h2>\n");
        html.append("            <div style='text-align: center; margin-top: 20px;'>\n");

        // CHOIX DU BON SVG
        if (metriqueChoisie.equals("Répartition par Plages de Prix")) {
            html.append(genererSectionHistogramme(transactions));
        } else if (metriqueChoisie.equals("Répartition par Plages de Surface")) {
            html.append(GenerateurSVG.genererCamembertPlagesSurface(transactions));
        } else {
            html.append(GenerateurSVG.genererCamembertTypeBien(transactions));
        }

        html.append("            </div>\n");
        html.append("        </div>\n");
        
        html.append("        <div class='panel'>\n");
        html.append("            <h2>Détails</h2>\n");
        html.append("            <p style='font-size:0.9em; color:#4b5563;'>Graphique généré dynamiquement à partir des filtres de sélection.</p>\n");
        html.append("        </div>\n");
        html.append("    </div>\n");
        html.append("</div>\n</body>\n</html>");

        try (FileWriter writer = new FileWriter(new File("visualisation.html"))) {
            writer.write(html.toString());
            System.out.println("Fichier visualisation.html créé avec succès !");
        } catch (IOException e) {
            System.err.println("Erreur d'écriture du fichier HTML : " + e.getMessage());
        }
    }

    public static String genererSectionHistogramme(List<Transaction> donneesFiltrees) {
        int[] distribution = MoteurFiltres.calculerDistributionPrix(donneesFiltrees);
        DiagColonnes histogramme = new DiagColonnes("Distribution des Valeurs Foncières");

        histogramme.ajouterDonnees("< 100k€", distribution[0]);
        histogramme.ajouterDonnees("100k - 250k", distribution[1]);
        histogramme.ajouterDonnees("250k - 500k", distribution[2]);
        histogramme.ajouterDonnees("500k - 1M", distribution[3]);
        histogramme.ajouterDonnees("> 1M€", distribution[4]);

        histogramme.colorier("blue"); 
        histogramme.agencer();

        StringBuilder svgComplet = new StringBuilder();
        svgComplet.append("<svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 800 500\" width=\"100%\" height=\"400px\">\n");
        svgComplet.append(histogramme.enSVG()); 
        svgComplet.append("\n</svg>");

        return svgComplet.toString();
    }
}