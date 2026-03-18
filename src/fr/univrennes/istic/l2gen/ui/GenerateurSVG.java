package fr.univrennes.istic.l2gen.ui;

import fr.univrennes.istic.l2gen.dvf.ExtracteurDATA.Transaction;
import fr.univrennes.istic.l2gen.visustats.Camembert;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GenerateurSVG {

    /**
     * Génère le code SVG d'un camembert représentant la répartition par Type de Bien
     * avec une légende sur le côté droit.
     */
    public static String genererCodeSVGCamembert(List<Transaction> transactions) {
        if (transactions.isEmpty()) return "";

        // 1. On compte le nombre de biens par type (Appartement, Maison, etc.)
        Map<String, Long> repartion = transactions.stream()
                .collect(Collectors.groupingBy(
                    t -> (t.typeLocal == null || t.typeLocal.trim().isEmpty()) ? "Inconnu" : t.typeLocal, 
                    Collectors.counting()
                ));

        // 2. Création de l'objet Camembert (centré en 150,150, rayon 100)
        Camembert cam = new Camembert(150, 150, 100);
        String[] couleurs = {"#e74c3c", "#3498db", "#2ecc71", "#f1c40f", "#9b59b6", "#34495e"};
        int i = 0;

        // Préparation de la légende
        StringBuilder legende = new StringBuilder();
        int positionXLegende = 320; // On place la légende à droite du camembert
        int positionYLegende = 50;  // On commence en haut

        for (Map.Entry<String, Long> entry : repartion.entrySet()) {
            double proportion = (double) entry.getValue() / transactions.size();
            String couleur = couleurs[i % couleurs.length];
            
            // On ajoute la part au camembert
            cam.ajouterSecteur(couleur, proportion);
            
            // --- CRÉATION DE LA LÉGENDE POUR CETTE PART ---
            int pourcentage = (int) Math.round(proportion * 100);
            String texteAffiche = entry.getKey() + " (" + pourcentage + "%)";
            
            // Le petit carré de couleur
            legende.append("<rect x='").append(positionXLegende).append("' y='").append(positionYLegende)
                   .append("' width='15' height='15' fill='").append(couleur).append("' rx='3' />\n");
            
            // Le texte juste à côté
            legende.append("<text x='").append(positionXLegende + 25).append("' y='").append(positionYLegende + 12)
                   .append("' font-family='sans-serif' font-size='14' fill='#333'>")
                   .append(texteAffiche).append("</text>\n");
            
            // On descend de 25 pixels pour la prochaine ligne de la légende
            positionYLegende += 25; 
            i++;
        }

        // 3. On retourne le code SVG enveloppé. 
        // /!\ On passe la largeur à 500 pour avoir la place d'afficher la légende /!\
        return "<svg width='500' height='300' viewBox='0 0 500 300' xmlns='http://www.w3.org/2000/svg'>\n" 
               + cam.enSVG() 
               + "\n" 
               + legende.toString() 
               + "</svg>";
    }
}