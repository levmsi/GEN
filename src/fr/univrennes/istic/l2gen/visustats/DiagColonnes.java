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
        this.formes.clear(); // On repart à zéro
        // Logique simplifiée : une barre par valeur de la première série
        double xInitial = 50;
        double largeurBarre = 40;
        double espace = 10;

        if (!series.isEmpty()) {
            double[] donnees = series.get(0);
            for (int i = 0; i < donnees.length; i++) {
                double valeur = donnees[i];
                // On crée un "Carré" que l'on va redimensionner pour en faire un rectangle
                // On le place de façon à ce que le bas soit aligné
                IForme barre = new Carre(new Point(xInitial + i * (largeurBarre + espace), 200), largeurBarre);
                barre.redimensionner(1, valeur / 10.0); // La hauteur dépend de la donnée
                this.formes.add(barre);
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
    // 1. Vérification du contrat (DbC)
    if (px <= 0 || py <= 0) {
        throw new IllegalArgumentException("Les facteurs d'échelle doivent être strictement positifs.");
    }

    // 2. Délégation : on redimensionne chaque barre interne
    for (IForme f : formes) {
        f.redimensionner(px, py);
    }
    
    // 3. Retourne l'instance pour l'API fluente
    return this;
}
}