package fr.univrennes.istic.l2gen;

import fr.univrennes.istic.l2gen.visustats.*;
import java.io.FileWriter;

public class TestVisualisation {
    public static void main(String[] args) {
        // 1. Initialisation
        IDataVisualiseur monDiag = new DiagBarres("Prix Immobilier");
        
        // 2. Données de test
        monDiag.ajouterDonnees("Janvier", 100.0, 150.0, 80.0, 200.0);
        monDiag.legender("Rennes", "Nantes", "Brest", "Vannes");
        
        // 3. Calcul de l'agencement
        monDiag.agencer();
        
        // 4. Génération du fichier HTML
        // On ajoute le xmlns pour que le navigateur reconnaisse le format SVG
        String svgInterne = monDiag.enSVG();
        String html = "<html>" +
                    "<body>" +
                    "<h1>Visualisation DVF - Test</h1>" +
                    "<svg width='1000' height='800' xmlns='http://www.w3.org/2000/svg' style='border:1px solid black;'>" +
                    svgInterne +
                    "</svg>" +
                    "</body>" +
                    "</html>";

        try (FileWriter writer = new FileWriter("output/mon_diagramme.html")) {
            writer.write(html);
            System.out.println("Succès ! Ouvrez 'output/mon_diagramme.html' dans votre navigateur.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}