package test.fr.univrennes.istic.l2gen;

import fr.univrennes.istic.l2gen.visustats.*;
import java.io.FileWriter;
import java.io.IOException;

public class TestVisualisation {
    public static void main(String[] args) {
        // 1. Créer le diagramme
        IDataVisualiseur diag = new DiagColonnes("Test Prix M2");
        
        // 2. Ajouter des données de test (ex: prix fictifs)
        diag.ajouterDonnees("Prix", 450.0, 300.0, 550.0, 200.0);
        diag.legender("Rennes", "Nantes", "Paris", "Brest");
        
        // 3. Calculer les positions et générer le SVG
    diag.agencer();
    String contenuSVG = diag.enSVG();
    System.out.println("DEBUG SVG : " + contenuSVG); // Regarde dans la console si du texte s'affiche

        // 4. Créer le fichier HTML
        String html = "<html><body><h1>Mon Diagramme</h1>"
            + "<svg width='1000' height='600' viewBox='0 0 1000 1000' xmlns='http://www.w3.org/2000/svg'>" 
            + contenuSVG
            + "</svg>"
            + "</body></html>";

        try (FileWriter fw = new FileWriter("output/test.html")) {
            fw.write(html);
            System.out.println("Fichier généré dans output/test.html !");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}