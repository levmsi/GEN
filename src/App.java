import fr.univrennes.istic.l2gen.geometrie.Carre;
import fr.univrennes.istic.l2gen.geometrie.Cercle;
import fr.univrennes.istic.l2gen.geometrie.Groupe;
import fr.univrennes.istic.l2gen.geometrie.IForme;
import fr.univrennes.istic.l2gen.geometrie.Ligne;
import fr.univrennes.istic.l2gen.geometrie.Polygone;
import fr.univrennes.istic.l2gen.geometrie.Rectangle;
import fr.univrennes.istic.l2gen.geometrie.Triangle;
import fr.univrennes.istic.l2gen.visustats.Camembert;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class App {
        public static void main(String[] args) throws Exception {
                // System.out.println("=== DÉBUT DES TESTS DU TRIANGLE ===\n");

                // // 1. Création
                // // On crée un triangle rectangle simple : (0,0), (10,0), (0,10)
                // // Largeur attendue : 10, Hauteur attendue : 10
                // Triangle tOriginal = new Triangle(0, 0, 10, 0, 0, 10);
                // System.out.println("1. Création du triangle original :");
                // System.out.println("   -> " + tOriginal.description());

                // // 2. Test Largeur / Hauteur
                // System.out.println("\n2. Test Dimensions :");
                // System.out.println("   Largeur (attendu 10.0) : " + tOriginal.largeur());
                // System.out.println("   Hauteur (attendu 10.0) : " + tOriginal.hauteur());

                // // 3. Test Centre
                // // Moyenne des X : (0+10+0)/3 = 3.333...
                // // Moyenne des Y : (0+0+10)/3 = 3.333...
                // Point centre = tOriginal.centre();
                // System.out.println("\n3. Test Centre :");
                // System.out.println("   Centre (attendu ~3.33, 3.33) : " + centre.x() + ", " + centre.y());

                // // 4. Test Déplacer (Immutabilité)
                // System.out.println("\n4. Test Déplacer (+5 en X, +5 en Y) :");
                // IForme tDeplace = tOriginal.deplacer(5, 5);
                // System.out.println("   Original (ne doit pas bouger) : " + tOriginal.description());
                // System.out.println("   Déplacé  (doit être à 5,5...) : " + tDeplace.description(0));

                // // 5. Test Redimensionner
                // System.out.println("\n5. Test Redimensionner (x2) :");
                // IForme tGrand = tOriginal.redimensionner(2, 2);
                // System.out.println("   Grand    (doit aller à 20,0)  : " + tGrand.description(2));

                // // 6. Test Colorier et SVG
                // System.out.println("\n6. Test Couleur et SVG :");
                // // Le triangle original doit être blanc
                // System.out.println("   SVG Original (attendu white) :\n   " + tOriginal.enSVG());

                // // On colorie en rouge
                // IForme tRouge = tOriginal.colorier("red");
                // System.out.println("   SVG Rouge    (attendu red)   :\n   " + tRouge.enSVG());

                // // Vérification finale que l'original n'est pas devenu rouge
                // System.out.println("   Vérification Original intact : " + tOriginal.enSVG().contains("white"));

                // System.out.println("\n=== ✅ FIN DES TESTS TRIANGLE ===");

                // System.out.println("=== DÉBUT DES TESTS DU CARRE ===\n");

                IForme monCarre = new Carre(10, 20, 30);

                Groupe tableau = new Groupe();
                tableau.ajouter(new Cercle(256, 256, 128));
                tableau.ajouter(new Ligne(128, 128, 128, 256, 256, 128, 256, 256));
                tableau.ajouter(new Polygone(128, 128, 128, 256, 256, 128, 256, 256));
                tableau.ajouter(new Rectangle(256, 256, 256, 128));
                tableau.ajouter(new Triangle(192, 128, 256, 128, 256, 256));
                tableau.ajouter(monCarre);

                Groupe camenbert = new Groupe();
                

                Camembert q = new Camembert (50 ,50 , 100);
                q.ajouterSecteur ( "red" , 0.25);
                q.ajouterSecteur ( "blue" , 0.5);
                q.ajouterSecteur ( "green" , 0.25);
                q.tourner(45);
                camenbert.ajouter(q.redimensionner(2, 2));

                


                System.out.println("--- Génération du fichier SVG Formes ---");

                try {
                        // On ajoute l'en-tête (avec une taille suffisamment grande pour tout voir)
                        String contenuSvg = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"600\" height=\"600\">\n"
                                        // On insère le rendu de TOUT le groupe
                                        + tableau.enSVG() + "\n" 
                                        // On ferme la balise principale
                                        + "</svg>";

                        // 3. On sauvegarde dans un fichier
                        Path cheminFichier = Paths.get("Formes.svg");
                        Files.writeString(cheminFichier, contenuSvg);

                        System.out.println("✅ Fichier sauvegardé avec succès !");
                        System.out.println("👉 Ouvre le fichier : " + cheminFichier.toAbsolutePath());

                } catch (Exception e) {
                        System.out.println("❌ Erreur : " + e.getMessage());
                }
         

                System.out.println("--- Génération du fichier SVG Camembert ---");

                try {
                        // On ajoute l'en-tête (avec une taille suffisamment grande pour tout voir)
                        String contenuSvg = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"600\" height=\"600\">\n"
                                        // On insère le rendu de TOUT le groupe
                                        + camenbert.enSVG() + "\n" 
                                        // On ferme la balise principale
                                        + "</svg>";

                        // 3. On sauvegarde dans un fichier
                        Path cheminFichier = Paths.get("Camembert.svg");
                        Files.writeString(cheminFichier, contenuSvg);

                        System.out.println("✅ Fichier sauvegardé avec succès !");
                        System.out.println("👉 Ouvre le fichier : " + cheminFichier.toAbsolutePath());

                } catch (Exception e) {
                        System.out.println("❌ Erreur : " + e.getMessage());
                }
        }

}
