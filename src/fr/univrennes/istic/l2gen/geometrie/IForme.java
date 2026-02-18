package fr.univrennes.istic.l2gen.geometrie;

import javax.swing.GroupLayout.Alignment;

public interface IForme {
    public Point centre();

    public IForme colorier(String... couleurs);

    public IForme deplacer(double dx, double dy);

    public String description(int n);

    public IForme dupliquer();
 
    public String enSVG();

    public double hauteur();

    public double largeur();

    public IForme redimensionner(double px, double py);

    public IForme tourner(int angle);

    public default IForme aligner(Alignement alignement, double cible) {
        double delta;
        switch (alignement) {
            case GAUCHE:
                delta = cible - this.centre().x();
                return this.deplacer(delta, 0);
            case DROITE:
                delta = cible - this.centre().x();
                return this.deplacer(delta, 0);
            case HAUT:
                delta = cible - this.centre().y();
                return this.deplacer(0, delta);
            case BAS:
                delta = cible - this.centre().y();
                return this.deplacer(0, delta);
            default:
                throw new IllegalArgumentException("Alignement inconnu: " + alignement);
        }
    }

    public enum Alignement {
        HAUT, BAS, DROITE, GAUCHE
    }
}
