package fr.univrennes.istic.l2gen.ui;

import fr.univrennes.istic.l2gen.dvf.ExtracteurDATA.Transaction;
import fr.univrennes.istic.l2gen.visustats.Camembert;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GenerateurSVG {

    public static String genererCamembertTypeBien(List<Transaction> transactions) {
        if (transactions.isEmpty()) return "";
        Map<String, Long> repartition = transactions.stream()
            .collect(Collectors.groupingBy(
                t -> (t.typeLocal == null || t.typeLocal.trim().isEmpty()) ? "Inconnu" : t.typeLocal, 
                Collectors.counting()
            ));
        return genererCodeSVGGenerique(repartition, transactions.size());
    }

    public static String genererCamembertPlagesPrix(List<Transaction> transactions) {
        if (transactions.isEmpty()) return "";
        Map<String, Long> repartition = transactions.stream()
            .collect(Collectors.groupingBy(t -> {
                double prix = 0;
                try {
                    if (t.valeurFonciere != null && !t.valeurFonciere.trim().isEmpty()) {
                        prix = Double.parseDouble(t.valeurFonciere.replace(",", "."));
                    }
                } catch (NumberFormatException e) { return "Inconnu"; }

                if (prix == 0) return "Non renseigné";
                if (prix < 100000) return "Moins de 100k€";
                if (prix < 250000) return "100k€ - 250k€";
                if (prix < 500000) return "250k€ - 500k€";
                if (prix < 1000000) return "500k€ - 1M€";
                return "Plus de 1M€";
            }, Collectors.counting()));
        return genererCodeSVGGenerique(repartition, transactions.size());
    }

    public static String genererCamembertPlagesSurface(List<Transaction> transactions) {
        if (transactions.isEmpty()) return "";
        Map<String, Long> repartition = transactions.stream()
            .collect(Collectors.groupingBy(t -> {
                double surface = 0;
                try {
                    if (t.surfaceTerrain != null && !t.surfaceTerrain.trim().isEmpty()) {
                        surface = Double.parseDouble(t.surfaceTerrain.replace(",", "."));
                    }
                } catch (NumberFormatException e) { return "Inconnu"; }

                if (surface == 0) return "0 m² (Ex: Appart)";
                if (surface < 200) return "Moins de 200 m²";
                if (surface < 500) return "200 - 500 m²";
                if (surface < 1000) return "500 - 1000 m²";
                return "Plus de 1000 m²";
            }, Collectors.counting()));
        return genererCodeSVGGenerique(repartition, transactions.size());
    }

    private static String genererCodeSVGGenerique(Map<String, Long> repartition, int total) {
        Camembert cam = new Camembert(150, 150, 100);
        String[] couleurs = {"#e74c3c", "#3498db", "#2ecc71", "#f1c40f", "#9b59b6", "#34495e", "#e67e22"};
        int i = 0;

        StringBuilder legende = new StringBuilder();
        int positionYLegende = 50;

        for (Map.Entry<String, Long> entry : repartition.entrySet()) {
            double proportion = (double) entry.getValue() / total;
            String couleur = couleurs[i % couleurs.length];
            
            cam.ajouterSecteur(couleur, proportion);
            
            int pourcentage = (int) Math.round(proportion * 100);
            String texteAffiche = entry.getKey() + " (" + pourcentage + "%)";
            
            legende.append("<rect x='320' y='").append(positionYLegende)
                   .append("' width='15' height='15' fill='").append(couleur).append("' rx='3' />\n");
            legende.append("<text x='345' y='").append(positionYLegende + 12)
                   .append("' font-family='sans-serif' font-size='14' fill='#333'>")
                   .append(texteAffiche).append("</text>\n");
            
            positionYLegende += 25; 
            i++;
        }

        return "<svg width='550' height='300' viewBox='0 0 550 300' xmlns='http://www.w3.org/2000/svg'>\n" 
               + cam.enSVG() + "\n" + legende.toString() + "</svg>";
    }
}