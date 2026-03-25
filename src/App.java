import fr.univrennes.istic.l2gen.geometrie.*;
import fr.univrennes.istic.l2gen.visustats.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class App {
        public static void main(String[] args) throws Exception {
                // System.out.println("=== DÉBUT DES TESTS DU TRIANGLE ===\n");

                // --- SECTION 1 : FORMES DE BASE ---
                IForme monCarre = new Carre(new Point(10, 20), 30);
                Groupe tableau = new Groupe();
                tableau.ajouter(new Cercle(256, 256, 128));
                tableau.ajouter(new Ligne(128, 128, 128, 256, 256, 128, 256, 256));
                tableau.ajouter(new Polygone(128, 128, 128, 256, 256, 128, 256, 256));
                tableau.ajouter(new Rectangle(256, 256, 256, 128));
                tableau.ajouter(new Triangle(192, 128, 256, 128, 256, 256));
                tableau.ajouter(monCarre);

                try {
                        String contenuSvg = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"800\" height=\"600\">\n"
                                        + "  <rect width=\"100%\" height=\"100%\" fill=\"white\" />\n" // Fond blanc
                                        + "</svg>";

                        Files.writeString(Paths.get("Emissions_CO2.svg"), contenuSvg);
                        System.out.println("✅ Graphique avec titre et fond blanc généré !");

                } catch (Exception e) {
                        e.printStackTrace();
                }

                // --- SECTION 2 : CAMEMBERT ---
                Groupe camenbert = new Groupe();
                Camembert q = new Camembert(50, 50, 100);
                q.ajouterSecteur("red", 0.25);
                q.ajouterSecteur("blue", 0.5);
                q.ajouterSecteur("green", 0.25);
                camenbert.ajouter(q.redimensionner(2, 2));

                try {
                        String contenuSvg = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"600\" height=\"600\">\n"
                                        + camenbert.enSVG() + "\n"
                                        + "</svg>";
                        Files.writeString(Paths.get("Camembert.svg"), contenuSvg);
                        System.out.println("✅ Fichier Camembert.svg sauvegardé !");
                } catch (Exception e) {
                        System.out.println("❌ Erreur Camembert : " + e.getMessage());
                }

                // --- SECTION 3 : DIAGRAMME EN BARRES (Horizontal) ---
                try {
                        IDataVisualiseur diagBarres = new DiagBarres("Émissions de CO2");
                        diagBarres.ajouterDonnees("2010", 2000.0, 6000.0, 16000.0, 5000.0, 1130.0);
                        diagBarres.ajouterDonnees("2016", 2500.0, 6200.0, 17500.0, 4800.0, 1200.0);
                        diagBarres.ajouterDonnees("2020", 2500.0, 6200.0, 17500.0, 4800.0, 1200.0);
                        diagBarres.legender("Afrique", "Amérique", "Asie", "Europe", "Océanie");
                        diagBarres.colorier("blue", "green", "red", "yellow", "brown");
                        diagBarres.agencer();

                        // Construction du SVG avec le rectangle de fond blanc
                        String contenuSvg = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"800\" height=\"600\">\n"
                                        + "  <rect width=\"100%\" height=\"100%\" fill=\"white\" />\n" // <-- CETTE
                                                                                                       // LIGNE AJOUTE
                                                                                                       // LE FOND BLANC
                                        + diagBarres.enSVG() + "\n"
                                        + "</svg>";

                        Files.writeString(Paths.get("Barres.svg"), contenuSvg);
                        System.out.println("✅ Fichier Barres.svg sauvegardé avec fond blanc !");
                } catch (Exception e) {
                        System.out.println("❌ Erreur Barres : " + e.getMessage());
                }

                // --- SECTION 4 : DIAGRAMME EN COLONNES (Vertical Côte à Côte) ---
                System.out.println("--- Génération du fichier SVG Colonnes ---");
                try {
                        IDataVisualiseur diagColonnes = new DiagColonnes("Émissions CO2");

                        // 1. On ajoute les données pour les 5 continents (Afrique, Amérique, Asie,
                        // Europe, Océanie)
                        diagColonnes.ajouterDonnees("2010", 2000.0, 6000.0, 16000.0, 5000.0, 1130.0);
                        diagColonnes.ajouterDonnees("2016", 2500.0, 6200.0, 17500.0, 4800.0, 1200.0);
                        diagColonnes.ajouterDonnees("2020", 3000.0, 6500.0, 18500.0, 4500.0, 1300.0);

                        // 2. On définit les noms des continents pour la légende du bas
                        diagColonnes.legender("Afrique", "Amérique", "Asie", "Europe", "Océanie");

                        // 3. On définit les couleurs (doit être fait AVANT agencer si tu veux qu'elles
                        // soient prises en compte)
                        diagColonnes.colorier("blue", "green", "red", "yellow", "brown");

                        // 4. On génère la disposition (calcul des barres, titre et légende)
                        diagColonnes.agencer();

                        // 5. Création du SVG avec fond blanc
                        String contenuSvg = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"800\" height=\"600\">\n"
                                        + "  <rect width=\"100%\" height=\"100%\" fill=\"white\" />\n"
                                        + diagColonnes.enSVG() + "\n"
                                        + "</svg>";

                        Files.writeString(Paths.get("Colonnes.svg"), contenuSvg);
                        System.out.println("✅ Fichier Colonnes.svg sauvegardé avec succès !");

                } catch (Exception e) {
                        System.out.println("❌ Erreur Colonnes : " + e.getMessage());
                        e.printStackTrace();
                }
        }

}
