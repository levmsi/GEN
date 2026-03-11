package fr.univrennes.istic.l2gen.visustats;

import fr.univrennes.istic.l2gen.geometrie.IForme;
import fr.univrennes.istic.l2gen.geometrie.Point;
import java.util.List;
import java.util.ArrayList;

public class DiagCamemberts implements IDataVisualiseur {
    // Attributs pour stocker les données (ex: prix au m2) et les légendes (ex: noms des villes)
    private List<double[]> seriesDonnees = new ArrayList<>();
    private String[] legendes;
    private String titre;

    public DiagCamemberts(String titre) {
        this.titre = titre;
    }

    @Override
    public IDataVisualiseur ajouterDonnees(String etiquette, double... valeurs) {
        // Ajoute une nouvelle série (ex: les données de l'année 2024)
        this.seriesDonnees.add(valeurs);
        return this;
    }

    @Override
    public IDataVisualiseur legender(String... legendes) {
        this.legendes = legendes;
        return this;
    }

    @Override
    public IDataVisualiseur agencer() {
        // Logique à implémenter : calculer la position de chaque barre (Carré/Rectangle)
        // en fonction des valeurs dans seriesDonnees.
        return this;
    }

    // Méthodes obligatoires de IForme (à déléguer ou implémenter)
    @Override public Point centre() { return new Point(0,0); }
    @Override public String enSVG() { return ""; } 
    @Override public IForme deplacer(double dx, double dy) { return this; }
    @Override public IForme colorier(String... couleurs) { return this; }
    @Override public IForme redimensionner(double px, double py) { return this; }
    @Override public IForme tourner(int angle) { return this; }
    @Override public IForme dupliquer() { return this; }
    @Override public String description(int n) { return "Diagramme en Camemberts : " + titre; }
    @Override public double hauteur() { return 0; }
    @Override public double largeur() { return 0; }
    @Override public IDataVisualiseur setOptions(String... options) { return this; }
}