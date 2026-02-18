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
        double dx = 0;
        double dy = 0;
        switch (alignement) {
            case GAUCHE:
                // Cible - bord gauche (centre - largeur/2)
                dx = cible - (this.centre().x() - this.largeur() / 2.0);
                break;
            case DROITE:
                // Cible - bord droit (centre + largeur/2)
                dx = cible - (this.centre().x() + this.largeur() / 2.0);
                break;
            case HAUT:
                // Cible - bord haut (centre - hauteur/2)
                dy = cible - (this.centre().y() - this.hauteur() / 2.0);
                break;
            case BAS:
                // Cible - bord bas (centre + hauteur/2)
                dy = cible - (this.centre().y() + this.hauteur() / 2.0);
                break;
            default:
                throw new IllegalArgumentException("Alignement inconnu: " + alignement);
        }
        return this.deplacer(dx, dy);
    }
}
