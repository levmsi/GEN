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
                        String contenuSvg = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"600\" height=\"600\">\n"
                                        + tableau.enSVG() + "\n"
                                        + "</svg>";
                        Files.writeString(Paths.get("Formes.svg"), contenuSvg);
                        System.out.println("✅ Fichier Formes.svg sauvegardé !");
                } catch (Exception e) {
                        System.out.println("❌ Erreur Formes : " + e.getMessage());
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
                        IDataVisualiseur diagBarres = new DiagBarres("Prix Moyen");
                        diagBarres.ajouterDonnees("Valeur", 500.0, 300.0, 250.0, 600.0);
                        diagBarres.legender("Rennes", "Nantes", "Brest", "Vannes");
                        diagBarres.agencer();
                        diagBarres.colorier("orange", "purple", "cyan", "brown");

                        String contenuSvg = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"800\" height=\"600\">\n"
                                        + diagBarres.enSVG() + "\n"
                                        + "</svg>";
                        Files.writeString(Paths.get("Barres.svg"), contenuSvg);
                        System.out.println("✅ Fichier Barres.svg sauvegardé !");
                } catch (Exception e) {
                        System.out.println("❌ Erreur Barres : " + e.getMessage());
                }

                // --- SECTION 4 : DIAGRAMME EN COLONNES (Vertical) ---
                System.out.println("--- Génération du fichier SVG Colonnes ---");
                try {
                        // Assure-toi d'avoir importé ou créé DiagColonnes
                        IDataVisualiseur diagColonnes = new DiagColonnes("Émissions CO2");

                        // On ajoute plusieurs séries pour tester le groupement (comme sur ton image
                        // CO2)
                        // Dans ta SECTION 4 :
                        diagColonnes.ajouterDonnees("2010", 15000.0, 7000.0, 4000.0);
                        diagColonnes.ajouterDonnees("2015", 17500.0, 6800.0, 4200.0);
                        diagColonnes.ajouterDonnees("2020", 18500.0, 6500.0, 4500.0);

                        diagColonnes.legender("2010", "2015", "2020");
                        diagColonnes.agencer();

                        // On définit une couleur par catégorie (ex: Asie, Amérique, Afrique)
                        diagColonnes.colorier("#E63946", "#2A9D8F", "#457B9D"); // Rouge, Vert, Bleu

                        String contenuSvg = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"800\" height=\"600\">\n"
                                        + diagColonnes.enSVG() + "\n"
                                        + "</svg>";

                        Files.writeString(Paths.get("Colonnes.svg"), contenuSvg);
                        System.out.println("✅ Fichier Colonnes.svg sauvegardé !");
                } catch (Exception e) {
                        System.out.println("❌ Erreur Colonnes : " + e.getMessage());
                }
        }

}
