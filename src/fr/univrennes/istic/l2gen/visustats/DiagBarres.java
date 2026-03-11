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
        double yInitial = 50;
        double hauteurBarre = 30; // La hauteur devient fixe pour des barres horizontales
        double espace = 15;

        if (!series.isEmpty()) {
            double[] donnees = series.get(0);
            for (int i = 0; i < donnees.length; i++) {
                double valeur = donnees[i];
                // On crée un "Carré" de base
                // On le place sur l'axe Y de manière descendante
                IForme barre = new Carre(new Point(100, yInitial + i * (hauteurBarre + espace)), hauteurBarre);
                
                // On redimensionne sur l'axe X pour créer la longueur de la barre
                // px = facteur d'échelle pour la largeur (la donnée)
                // py = 1 (on garde la hauteur fixe définie par le Carré)
                barre.redimensionner(valeur / 10.0, 1); 
                
                this.formes.add(barre);
            }
        }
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
        for (IForme f : formes) f.tourner(angle);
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