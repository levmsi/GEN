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
