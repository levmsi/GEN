package fr.univrennes.istic.l2gen.geometrie;

/**
 * Représente un cercle dans un plan géométrique en 2 dimensions.
 * <p>
 * Cette classe implémente l'interface {@link IForme} et se définit par un point central
 * et un rayon.
 * </p>
 *
 * @author VotreNom
 * @version 1.0
 */
public class Cercle implements IForme {

    /** Le centre du cercle. */
    private Point centre;

    /** Le rayon du cercle. */
    private double rayon;

    /**
     * Construit un nouveau Cercle à partir de coordonnées cartésiennes.
     *
     * @param x La coordonnée X du centre.
     * @param y La coordonnée Y du centre.
     * @param r Le rayon du cercle.
     */
    public Cercle(double x, double y, double r) {
        centre = new Point(x, y);
        rayon = r;
    }

    /**
     * Construit un nouveau Cercle à partir d'un objet Point existant.
     *
     * @param p Le point central du cercle.
     * @param r Le rayon du cercle.
     */
    public Cercle(Point p, double r) {
        centre = p;
        rayon = r;
    }

    /**
     * Retourne le point central du cercle.
     * <p>
     * Note : Cette méthode renvoie une nouvelle instance de {@link Point}
     * pour protéger l'encapsulation de l'objet (copie défensive).
     * </p>
     *
     * @return Une copie du point central.
     */
    @Override
    public Point centre() {
        return new Point(centre.x(), centre.y());
    }

    /**
     * Génère une description textuelle du cercle avec une indentation spécifique.
     *
     * @param indentation Le nombre de niveaux d'indentation (chaque niveau ajoute 2 espaces).
     * @return Une chaîne de caractères décrivant le cercle (centre et rayon).
     */
    @Override
    public String description(int indentation) {
        String espaces = "";
        for(int i=0; i < indentation; i++) {
            espaces += "  ";
        }
        // Note: largeur() / 2 équivaut au rayon
        return espaces + "Cercle centre=" + centre().x() + "," + centre().y() + " r=" + largeur() / 2;
    }

    /**
     * Retourne la hauteur totale du cercle (son diamètre).
     *
     * @return Le diamètre du cercle (2 * rayon).
     */
    @Override
    public double hauteur() {
        return rayon * 2;
    }

    /**
     * Retourne la largeur totale du cercle (son diamètre).
     *
     * @return Le diamètre du cercle (2 * rayon).
     */
    @Override
    public double largeur() {
        return rayon * 2;
    }

    /**
     * Déplace le centre du cercle selon un décalage donné.
     *
     * @param x Le décalage à appliquer sur l'axe X.
     * @param y Le décalage à appliquer sur l'axe Y.
     */

    public IForme deplacer(double x, double y) {
        centre = new Point(centre.x() + x, centre.y() + y);
        return this;
    }

    /**
     * Crée et retourne une copie de ce cercle.
     *
     * @return Une nouvelle instance de Cercle avec les mêmes propriétés.
     */
    @Override
    
    public IForme dupliquer() {
        return new Cercle(centre, rayon);
    }

    /**
     * Redimensionne le cercle en fonction de nouvelles dimensions de boite englobante.
     * <p>
     * Comme un cercle doit rester rond, le nouveau rayon sera calculé sur la base
     * de la plus petite dimension fournie (minimum entre x et y) divisée par 2,
     * ou simplement le minimum entre x et y si ces valeurs représentent le rayon attendu.
     * (Selon la logique actuelle : rayon = min(x, y)).
     * </p>
     *
     * @param x La nouvelle largeur souhaitée (ou facteur X).
     * @param y La nouvelle hauteur souhaitée (ou facteur Y).
     */
    @Override
    public IForme redimensionner(double x, double y) {
        rayon = Math.min(x, y);
        return this; // On retourne l'objet lui-même
    }
}