package fr.univrennes.istic.l2gen.visustats;

import fr.univrennes.istic.l2gen.geometrie.*;
import java.util.ArrayList;
import java.util.List;

public class DiagBarres implements IDataVisualiseur {
    private String titre;
    private List<double[]> series = new ArrayList<>();
    private String[] legendes;
    private List<IForme> formes = new ArrayList<>();

    public DiagBarres(String titre) {
        this.titre = titre;
    }

    @Override
    public IDataVisualiseur ajouterDonnees(String etiquette, double... valeurs) {
        if (valeurs == null || valeurs.length == 0) {
            throw new IllegalArgumentException("Les données ne peuvent pas être vides");
        }
        this.series.add(valeurs);
        return this;
    }

    @Override
    public IDataVisualiseur legender(String... legendes) {
        this.legendes = legendes;
        return this;
    }

    @Override
    public IDataVisualiseur agencer() {
        this.formes.clear();
        if (series.isEmpty())
            return this;

        // --- PARAMÈTRES ---
        double xAxeY = 80.0;
        double ySol = 400.0; // Le bas du graphique
        double largeurBarre = 60.0; // Les barres empilées sont souvent plus larges
        double espaceEntreGroupes = 100.0;
        double hMaxGraph = 300.0; // Hauteur totale maximum du cumul
        double fontSize = 12.0;

        // 1. TROUVER LE MAXIMUM DE LA SOMME (pour l'échelle)
        // Contrairement à avant, on cherche la somme la plus grande d'un groupe
        double maxSomme = 0;
        for (double[] serie : series) {
            double somme = 0;
            for (double d : serie)
                somme += d;
            if (somme > maxSomme)
                maxSomme = somme;
        }
        if (maxSomme == 0)
            maxSomme = 1;

        // 2. GÉNÉRATION DES EMPILEMENTS
        for (int j = 0; j < series.size(); j++) {
            double[] donnees = series.get(j);
            double xGroupe = xAxeY + 50 + j * (largeurBarre + espaceEntreGroupes);

            // Variable pour garder trace de l'endroit où on s'est arrêté d'empiler
            double yCumule = ySol;

            for (int i = 0; i < donnees.length; i++) {
                // Hauteur de la portion actuelle
                double hauteurPortion = (donnees[i] / maxSomme) * hMaxGraph;

                // On dessine le rectangle
                // Il commence à (yCumule - hauteur) pour monter
                IForme portion = new Rectangle(xGroupe, yCumule - hauteurPortion, largeurBarre, hauteurPortion);
                this.formes.add(portion);

                // ON MET À JOUR LE CUMUL : la prochaine portion sera au-dessus
                yCumule -= hauteurPortion;
            }

            // Légende sous la pile (ex: "2010")
            if (legendes != null && j < legendes.length) {
                this.formes.add(new Texte(xGroupe + largeurBarre / 2, ySol + 20, fontSize, legendes[j]));
            }
        }

        // 3. AXE HORIZONTAL
        this.formes.add(new Ligne(xAxeY, ySol, xAxeY + 500, ySol));

        return this;
    }
    // --- Implémentation de IForme (Contrats et Délégation) ---

    @Override
    public IForme redimensionner(double px, double py) {
        if (px <= 0 || py <= 0) {
            throw new IllegalArgumentException("Les facteurs d'échelle doivent être positifs");
        }
        for (IForme f : formes) {
            f.redimensionner(px, py);
        }
        return this;
    }

    @Override
    public String enSVG() {
        StringBuilder svg = new StringBuilder();
        for (IForme f : formes) {
            svg.append(f.enSVG()).append("\n");
        }
        return svg.toString();
    }

    @Override
    public IForme deplacer(double dx, double dy) {
        for (IForme f : formes) {
            f.deplacer(dx, dy);
        }
        return this;
    }

    @Override
    public IForme colorier(String... couleurs) {
        for (int i = 0; i < formes.size(); i++) {
            formes.get(i).colorier(couleurs[i % couleurs.length]);
        }
        return this;
    }

    @Override
    public double largeur() {
        double max = 0;
        for (IForme f : formes) {
            max = Math.max(max, f.largeur());
        }
        return max;
    }

    @Override
    public double hauteur() {
        double h = 0;
        for (IForme f : formes) {
            h += f.hauteur();
        }
        return h;
    }

    @Override
    public Point centre() {
        return new Point(largeur() / 2, hauteur() / 2);
    }

    @Override
    public IForme tourner(int angle) {
        for (IForme f : formes)
            f.tourner(angle);
        return this;
    }

    @Override
    public String description(int n) {
        return "  ".repeat(n) + "Diagramme en Barres (H) : " + titre;
    }

    @Override
    public IForme dupliquer() {
        DiagBarres copie = new DiagBarres(this.titre);
        // Logique de copie des données à ajouter si nécessaire
        return copie;
    }

    @Override
    public IDataVisualiseur setOptions(String... options) {
        return this;
    }
}