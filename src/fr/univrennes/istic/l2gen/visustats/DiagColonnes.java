package fr.univrennes.istic.l2gen.visustats;

import fr.univrennes.istic.l2gen.geometrie.*;
import java.util.ArrayList;
import java.util.List;

public class DiagColonnes implements IDataVisualiseur {
    private String titre;
    private List<double[]> series = new ArrayList<>();
    private String[] legendes;
    // La liste qui contient les formes réelles (les barres)
    private List<IForme> formes = new ArrayList<>();

    public DiagColonnes(String titre) {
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

        // --- PARAMÈTRES DE MISE EN PAGE ---
        double xAxeY = 80.0;
        double ySol = 450.0; // La coordonnée Y de l'axe horizontal (le sol)
        double hMaxGraph = 350.0; // Hauteur maximum en pixels pour la plus grande valeur
        double largeurBarre = 25.0;
        double espaceEntreGroupes = 70.0;
        double espaceInterne = 5.0;
        double fontSize = 14.0;

        // 1. CALCUL DU MAXIMUM (pour l'échelle)
        double maxVal = 0;
        for (double[] serie : series) {
            for (double d : serie) {
                if (d > maxVal)
                    maxVal = d;
            }
        }
        if (maxVal == 0)
            maxVal = 1;

        // 2. CRÉATION DES COLONNES
        for (int j = 0; j < series.size(); j++) {
            double[] donnees = series.get(j);

            // Calcul du X de départ pour le groupe (ex: 2010, 2015...)
            double xGroupe = xAxeY + 30 + j * (donnees.length * (largeurBarre + espaceInterne) + espaceEntreGroupes);

            for (int i = 0; i < donnees.length; i++) {
                // Calcul de la hauteur proportionnelle
                double h = (donnees[i] / maxVal) * hMaxGraph;

                // --- CALCULS POUR LE CENTRE (Requis par ta classe Rectangle) ---
                // Le X du centre : début du groupe + index de barre + moitié de la largeur
                double xCentre = xGroupe + i * (largeurBarre + espaceInterne) + (largeurBarre / 2.0);

                // Le Y du centre : pour que le bas touche ySol, le centre doit être à (ySol -
                // h/2)
                double yCentre = ySol - (h / 2.0);

                // Création du rectangle (x, y, largeur, hauteur) -> ici x et y sont le centre
                IForme colonne = new Rectangle(xCentre, yCentre, largeurBarre, h);
                this.formes.add(colonne);
            }

            // 3. AJOUT DES LÉGENDES SOUS LE GROUPE
            if (legendes != null && j < legendes.length) {
                double xTexte = xGroupe + (donnees.length * (largeurBarre + espaceInterne)) / 2.0;
                this.formes.add(new Texte(xTexte, ySol + 25, fontSize, legendes[j]));
            }
        }

        // 4. DESSIN DES AXES (Pour vérifier l'alignement)
        // L'axe horizontal est tracé pile sur ySol
        this.formes.add(new Ligne(xAxeY, ySol, xAxeY + 600, ySol));
        // L'axe vertical
        this.formes.add(new Ligne(xAxeY, ySol, xAxeY, ySol - hMaxGraph - 20));

        return this;
    }
    // --- Implémentation de IForme par délégation ---

    @Override
    public String enSVG() {
        StringBuilder svg = new StringBuilder();
        for (IForme f : formes) {
            svg.append(f.enSVG());
        }
        return svg.toString();
    }

    @Override
    public IForme deplacer(double dx, double dy) {
        for (IForme f : formes)
            f.deplacer(dx, dy);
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
        double total = 0;
        for (IForme f : formes)
            total += f.largeur();
        return total;
    }

    @Override
    public double hauteur() {
        double max = 0;
        for (IForme f : formes)
            max = Math.max(max, f.hauteur());
        return max;
    }

    // Autres méthodes requises par l'interface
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
        return " ".repeat(n) + "Diagramme Colonnes: " + titre;
    }

    @Override
    public IForme dupliquer() {
        return new DiagColonnes(titre);
        /* À compléter */ }

    @Override
    public IDataVisualiseur setOptions(String... options) {
        return this;
    }

    @Override
    public IForme redimensionner(double px, double py) {
        if (px <= 0 || py <= 0) {
            throw new IllegalArgumentException("Les facteurs d'échelle doivent être strictement positifs.");
        }

        // On délègue à chaque forme (Rectangle, Ligne, Texte)
        // Le package geometrie doit gérer la mise à l'échelle des coordonnées ET des
        // tailles.
        for (IForme f : formes) {
            f.redimensionner(px, py);
        }

        return this;
    }
}