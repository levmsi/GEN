package fr.univrennes.istic.l2gen.geometrie;

import java.util.Locale;

public class Carre implements IForme {
    private Point centre;
    private double cote;
    private String couleur = "white";
    private String couleurTrait = "black";
    private int angle = 0;

    public Carre(Point centre, double cote) {
        this.centre = centre;
        this.cote = cote;
    }

    /**
     * @param x    Coordonnée X du coin supérieur gauche
     * @param y    Coordonnée Y du coin supérieur gauche.
     * @param cote Longueur du côté du carré.
     */
    public Carre(double x, double y, double cote) {
        this(new Point(x, y), cote);
    }

    /**
     * Calcule le centre géométrique (isobarycentre) du carré.
     * * @return Un nouvel objet Point représentant le centre du carré.
     */
    @Override
    public Point centre() {
        return new Point(centre.x() + cote / 2, centre.y() + cote / 2);
    }

    /**
     * Déplace le carré selon les vecteurs de translation fournis.
     * Cette méthode suit l'API fluente.
     * * @param dx Déplacement sur l'axe des X.
     *
     * @param dy Déplacement sur l'axe des Y.
     * @return L'instance actuelle du carré (this) pour le chaînage.
     */
    @Override
    public IForme deplacer(double dx, double dy) {
        this.centre = centre.plus(dx, dy);
        return this;
    }

    /**
     * Modifie la couleur de remplissage du carré.
     * * @param couleurs Liste variable de chaînes de caractères (couleurs).
     * Seule la première est utilisée pour le remplissage simple.
     *
     * @return L'instance actuelle du carré (this).
     */
    @Override
    public IForme colorier(String... couleurs) {
        if (couleurs.length > 0) {
            this.couleur = couleurs[0];
        }
        return this;
    }

    /**
     * Redimensionne le carré par rapport à son centre.
     * * @param px Facteur d'échelle pour la largeur.
     *
     * @param py Facteur d'échelle pour la hauteur.
     * @return L'instance actuelle du carré (this).
     */
    @Override
    public IForme redimensionner(double px, double py) {
        // Pour un carré, on peut multiplier le côté par px (échelle uniforme)
        this.cote = this.cote * px;
        return this;
    }

    /**
     * Génère la représentation SVG du carré.
     * * @return Une chaîne de caractères contenant la balise {@code <rect>} ou
     * {@code <polygon>}.
     */
    @Override
    public String enSVG() {
        // 1. On calcule les coordonnées du coin en haut à gauche
        // On recule d'une demi-longueur de côté sur l'axe X et sur l'axe Y
        double coinX = centre.x() - (cote / 2.0);
        double coinY = centre.y() - (cote / 2.0);

        // On n'ajoute la rotation que si l'angle est différent de 0
        String transformation = "";
        if (this.angle != 0) {
            transformation = String.format(" transform=\"rotate(%d, %.1f, %.1f)\"",
                    this.angle, centre.x(), centre.y());
        }
        // 2. On génère la chaîne avec String.format (notez l'utilisation de coinX et
        // coinY)
        return String.format(
                Locale.US,
                "<rect x=\"%f\" y=\"%f\" width=\"%f\" height=\"%f\" fill=\"%s\" stroke=\"%s\" />",
                coinX, coinY, cote, cote, couleur, couleurTrait, transformation);
    }

    @Override
    public String description(int indentation) {
        String margin = "  ".repeat(indentation);
        return String.format("%sCarré (x=%f, y=%f) côté=%f angle=%d", margin, centre.x(), centre.y(), cote, this.angle);
    }

    @Override
    public IForme dupliquer() {
        return new Carre(centre.x(), centre.y(), cote).colorier(couleur);
    }

    @Override
    public double hauteur() {
        return cote;
    }

    @Override
    public double largeur() {
        return cote;
    }

    @Override

    public IForme tourner(int angle) {
        this.angle = (this.angle + angle) % 360; // On cumule les rotations
        return this; // API Fluent
    }
}

