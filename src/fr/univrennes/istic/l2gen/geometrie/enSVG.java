package fr.univrennes.istic.l2gen.geometrie;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class enSVG {
    static public void toSvg(String path, IForme formes) {
        try {
            // On ajoute l'en-tête (avec une taille suffisamment grande pour tout voir)
            String contenuSvg = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"800\" height=\"600\">\n"
                    // On insère le rendu de TOUT le groupe
                    + "  "
                    + formes.enSVG() 
                    + "\n"
                    // On ferme la balise principale
                    + "</svg>";

            // 3. On sauvegarde dans un fichier
            Path cheminFichier = Paths.get(path);
            Files.writeString(cheminFichier, contenuSvg);

            System.out.println("✅ Fichier sauvegardé avec succès !");
            System.out.println("👉 Ouvre le fichier : " + cheminFichier.toAbsolutePath());

        } catch (Exception e) {
            System.out.println("❌ Erreur : " + e.getMessage());
        }
    }
}
