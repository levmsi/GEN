package fr.univrennes.istic.l2gen.ui;

import fr.univrennes.istic.l2gen.visustats.Camembert;
import fr.univrennes.istic.l2gen.geometrie.Groupe;
import fr.univrennes.istic.l2gen.dvf.ExtracteurDATA.Transaction;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GenerateurSVG {

    /**
     * Génère le code SVG d'un camembert représentant la répartition par Type de Bien
     */
    public static String genererCodeSVGCamembert(List<Transaction> transactions) {
        if (transactions.isEmpty()) return "";

        // 1. On compte le nombre de biens par type (Appartement, Maison, etc.)
        Map<String, Long> repartion = transactions.stream()
                .collect(Collectors.groupingBy(
                    t -> (t.typeLocal == null || t.typeLocal.isEmpty()) ? "Inconnu" : t.typeLocal, 
                    Collectors.counting()
                ));

        // 2. Création de l'objet Camembert (centré en 150,150, rayon 100)
        Camembert cam = new Camembert(150, 150, 100);
        String[] couleurs = {"#e74c3c", "#3498db", "#2ecc71", "#f1c40f", "#9b59b6", "#34495e"};
        int i = 0;

        for (Map.Entry<String, Long> entry : repartion.entrySet()) {
            double proportion = (double) entry.getValue() / transactions.size();
            String couleur = couleurs[i % couleurs.length];
            cam.ajouterSecteur(couleur, proportion);
            i++;
        }

        // 3. On retourne le code SVG enveloppé dans une balise <svg>
        return "<svg width='300' height='300' viewBox='0 0 300 300'>\n" 
               + cam.enSVG() 
               + "\n</svg>";
    }
}