package fr.univrennes.istic.l2gen.visustats;

import fr.univrennes.istic.l2gen.geometrie.*;
import java.util.ArrayList;
import java.util.List;

public class DiagColonnes implements IDataVisualiseur {
    private String titre;
    private List<double[]> series = new ArrayList<>();
    // La liste qui contient les formes réelles (les barres)
    private List<IForme> formes = new ArrayList<>();
    private String[] legendesCategories;
    private String[] tabCouleurs = { "blue", "green", "red", "yellow", "brown" };
    private List<String> etiquettes = new ArrayList<>();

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
        this.legendesCategories = legendes;
        return this;
    }

    @Override
    public IDataVisualiseur agencer() {
        this.formes.clear();
        if (series.isEmpty())
            return this;

        // --- PARAMÈTRES DE MISE EN PAGE ---
        double xAxeY = 100.0;
        double ySol = 450.0;
        double hMaxGraph = 350.0;
        double maxEchelle = 30130.0; // Ton échelle de référence

        double largeurBarre = 25.0; // Largeur d'une seule colonne (continent)
        double espaceInterne = 2.0; // Petit espace entre les colonnes d'un même groupe
        double espaceEntreGroupes = 60.0;

        // 1. AJOUT DU TITRE
        this.formes.add(new Texte(400, 30, 18, "Emissions de CO2 (en Mt)"));

        // 2. GRADUATIONS AXE Y
        double[] graduationsY = { 3560, 7120, 10660, 14240, 17800 };
        for (double val : graduationsY) {
            double yGrad = ySol - (val / maxEchelle) * hMaxGraph;
            this.formes.add(new Ligne(xAxeY - 5, yGrad, xAxeY, yGrad));
            this.formes.add(new Texte(xAxeY - 45, yGrad + 5, 12, String.valueOf((int) val)));
        }

        // 3. CRÉATION DES COLONNES (Côte à côte par année)
        double xGroupeCourant = xAxeY + 20;

        for (int j = 0; j < series.size(); j++) {
            double[] donnees = series.get(j);

            for (int i = 0; i < donnees.length; i++) {
                double h = (donnees[i] / maxEchelle) * hMaxGraph;
                if (h <= 0)
                    h = 1; // Pour qu'une barre très petite soit visible

                // Calcul du X pour chaque continent dans le groupe
                double xCentre = xGroupeCourant + i * (largeurBarre + espaceInterne) + (largeurBarre / 2.0);
                double yCentre = ySol - (h / 2.0);

                Rectangle colonne = new Rectangle(xCentre, yCentre, largeurBarre, h);
                // On applique la couleur : Afrique (bleu), Amérique (vert)...
                colonne.colorier(tabCouleurs[i % tabCouleurs.length]);
                this.formes.add(colonne);
            }

            // AJOUT DE L'ANNÉE SOUS LE GROUPE (Centré sous les 5 barres)
            double largeurTotaleGroupe = donnees.length * (largeurBarre + espaceInterne);
            if (j < etiquettes.size()) {
                this.formes
                        .add(new Texte(xGroupeCourant + (largeurTotaleGroupe / 2.0), ySol + 30, 14, etiquettes.get(j)));
            }

            // On décale x pour l'année suivante
            xGroupeCourant += largeurTotaleGroupe + espaceEntreGroupes;
        }

        // 4. DESSIN DES AXES
        this.formes.add(new Ligne(xAxeY, ySol, xGroupeCourant, ySol)); // Axe X
        this.formes.add(new Ligne(xAxeY, ySol, xAxeY, ySol - hMaxGraph - 20)); // Axe Y

        // 5. DESSIN DE LA LÉGENDE DYNAMIQUE (Identique à DiagBarres)
        if (legendesCategories != null) {
            double xLeg = xAxeY;
            double yLeg = ySol + 70;
            for (int i = 0; i < legendesCategories.length; i++) {
                Rectangle r = new Rectangle(xLeg + 7.5, yLeg, 15, 15);
                r.colorier(tabCouleurs[i % tabCouleurs.length]);
                this.formes.add(r);
                this.formes.add(new Texte(xLeg + 55, yLeg + 5, 12, legendesCategories[i]));

                xLeg += 130;
                if (xLeg > 750) {
                    xLeg = xAxeY;
                    yLeg += 25;
                }
            }
        }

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