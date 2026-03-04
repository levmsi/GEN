package fr.univrennes.istic.l2gen.visustats;

import fr.univrennes.istic.l2gen.geometrie.IForme;
import fr.univrennes.istic.l2gen.geometrie.Point;

public class Camembert implements IForme {
    private String nom;
    private double valeur;
    private String couleur;

    public Camembert(String nom, double valeur, String couleur) {
        this.nom = nom;
        this.valeur = valeur;
        this.couleur = couleur;
    }

    @Override
    public String description(int n) {
        return String.format("%sCamembert %s=%.1f Couleur=%s", "  ".repeat(n), nom, valeur, couleur);
    }

    @Override
    public IForme colorier(String... couleurs) {
        if (couleurs.length > 0) {
            this.couleur = couleurs[0];
        }
        return this;
    }

    @Override
    public IForme deplacer(double dx, double dy) {
        // Un camembert n'a pas de position, donc on ne fait rien
        return this;
    }

    @Override
    public IForme dupliquer() {
        return new Camembert(this.nom, this.valeur, this.couleur);
    }

    @Override
    public String enSVG() {
        // Le SVG d'un camembert est plus complexe à générer correctement,
        // mais pour l'instant on peut retourner une simple représentation textuelle.
        return String.format("<text fill=\"%s\">%s: %.1f</text>", couleur, nom, valeur);
    }

    @Override
    public double hauteur() {
        return 0; // Pas de hauteur définie pour un camembert
    }

    @Override
    public double largeur() {
        return 0; // Pas de largeur définie pour un camembert
    }

    @Override
    public IForme redimensionner(double px, double py) {
        // Le redimensionnement n'est pas applicable à un camembert
        return this;
    }

    @Override
    public IForme tourner(int angle) {
        // La rotation n'est pas applicable à un camembert
        return this;
    }

    @Override
    public Point centre() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'centre'");
    }

}
