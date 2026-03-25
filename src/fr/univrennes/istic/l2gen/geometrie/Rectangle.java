package fr.univrennes.istic.l2gen.geometrie;

/**
 * La classe Rectangle représente une forme géométrique rectangulaire.
 * Elle est définie par son centre, sa largeur et sa hauteur.
 * Cette classe implémente l'interface IForme et permet la manipulation
 * de la figure (déplacement, redimensionnement, coloriage, etc.).
 * * @author qleguerannic
 */
public class Rectangle implements IForme {

    /** Le point central du rectangle. */
    private Point centre;
    /** La largeur du rectangle. */
    private double largeur;
    /** La hauteur du rectangle. */
    private double hauteur;
    /** La couleur de remplissage du rectangle (par défaut "white"). */
    private String couleur = "white";
    private String couleurTrait = "black";

    private int angle = 0;

    /**
     * Construit un nouveau Rectangle à partir de coordonnées et de dimensions.
     *
     * @param x       La coordonnée X du centre du rectangle.
     * @param y       La coordonnée Y du centre du rectangle.
     * @param largeur La largeur du rectangle.
     * @param hauteur La hauteur du rectangle.
     */
    public Rectangle(double x, double y, double largeur, double hauteur) {
        this.centre = new Point(x, y);
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    /**
     * Construit un nouveau Rectangle à partir d'un point central et de dimensions.
     *
     * @param centre  Le point représentant le centre du rectangle.
     * @param largeur La largeur du rectangle.
     * @param hauteur La hauteur du rectangle.
     */
    public Rectangle(Point centre, double largeur, double hauteur) {
        this.centre = centre;
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    /**
     * Retourne une description textuelle de l'objet Rectangle.
     * La description inclut le centre, la largeur, la hauteur et la couleur.
     *
     * @param indentation Le niveau d'indentation (nombre de tabulations ou
     *                    d'espaces) pour l'affichage.
     * @return Une chaîne de caractères décrivant le rectangle.
     */
    @Override
    public String description(int indentation) {
        String espaces = "";
        for (int i = 0; i < indentation; i++) {
            espaces += "  ";
        }
        return espaces + "Rectangle Centre=" + centre.x() + "," + centre.y() 
       + " L=" + largeur + " H=" + hauteur + " Couleur=" + couleur + " angle=" + this.angle;
    }

    /**
     * Récupère le point central du rectangle.
     *
     * @return Le point centre.
     */
    @Override
    public Point centre() {
        return this.centre;
    }

    /**
     * Récupère la hauteur du rectangle.
     *
     * @return La hauteur.
     */
    @Override
    public double hauteur() {
        return this.hauteur;
    }

    /**
     * Récupère la largeur du rectangle.
     *
     * @return La largeur.
     */
    @Override
    public double largeur() {
        return this.largeur;
    }

    /**
     * Colorie le rectangle avec la couleur spécifiée.
     * Si plusieurs couleurs sont fournies, seule la première est utilisée.
     *
     * @param couleurs La ou les couleurs à appliquer (ex: "red", "#FF0000").
     * @return L'instance courante du rectangle (this) pour permettre le chaînage
     *         (Fluent API).
     */
    @Override
    public IForme colorier(String... couleurs) {
        if (couleurs.length > 0) {
            this.couleur = couleurs[0];
        }

        if (couleurs.length > 1) {
            this.couleurTrait = couleurs[1];
        }

        return this;
    }

    /**
     * Déplace le rectangle selon un vecteur (dx, dy).
     * Le centre du rectangle est mis à jour.
     *
     * @param dx Le déplacement en X.
     * @param dy Le déplacement en Y.
     * @return L'instance courante du rectangle (this) pour permettre le chaînage
     *         (Fluent API).
     */
    @Override
    public IForme deplacer(double dx, double dy) {
        this.centre = this.centre.plus(dx, dy);
        return this;
    }

    /**
     * Crée une copie indépendante (clone) de ce rectangle.
     * La copie possède les mêmes caractéristiques (centre, dimensions, couleur)
     * mais est une instance distincte en mémoire.
     *
     * @return Une nouvelle instance de Rectangle identique à l'original.
     */
    @Override
    public IForme dupliquer() {
        Rectangle copie = new Rectangle(this.centre, this.largeur, this.hauteur);
        copie.colorier(this.couleur, this.couleurTrait);
        copie.tourner(this.angle);
        return copie;
    }

    /**
     * Génère la représentation SVG du rectangle.
     * Calcule les coordonnées du coin supérieur gauche à partir du centre,
     * car la balise SVG &lt;rect&gt; utilise l'origine (x,y) en haut à gauche.
     *
     * @return Une chaîne contenant la balise SVG représentant le rectangle.
     */
    
    @Override
    public String enSVG() {
        double x = centre.x() - (largeur / 2);
        double y = centre.y() - (hauteur / 2);

        String transform = (this.angle != 0) ? " transform=\"rotate(" + this.angle + ")\"" : "";

        return "<rect x=\"" + x + "\" y=\"" + y + 
            "\" width=\"" + this.largeur + "\" height=\"" + this.hauteur + 
            "\" fill=\"" + this.couleur + "\" stroke=\"" + this.couleurTrait + "\"" + transform + "/>";
    }

    /**
     * Redimensionne le rectangle en multipliant sa largeur et sa hauteur par des
     * coefficients.
     *
     * @param px Le coefficient multiplicateur pour la largeur.
     * @param py Le coefficient multiplicateur pour la hauteur.
     * @return L'instance courante du rectangle (this) pour permettre le chaînage
     *         (Fluent API).
     */
@Override
public IForme redimensionner(double px, double py) {
    this.largeur = this.largeur * px;
    this.hauteur = this.hauteur * py;
    
    double nouveauX = this.centre.x() * px;
    double nouveauY = this.centre.y() * py;
    this.centre = new Point(nouveauX, nouveauY);
    
    return this;
}

    @Override
    public IForme tourner(int angle) {
        this.angle += angle;
        return this;
    }   

}