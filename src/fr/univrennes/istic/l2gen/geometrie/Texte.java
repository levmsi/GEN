package fr.univrennes.istic.l2gen.geometrie;

import java.util.Locale;

/**
 * La classe Texte représente une chaîne de caractères positionnée graphiquement
 * dans un plan 2D.
 * Elle implémente l'interface IForme pour permettre sa manipulation
 * (déplacement, redimensionnement, coloriage).
 * <p>
 * Le texte est défini par une position (son centre), une taille de police et le
 * contenu textuel.
 * </p>
 */
public class Texte implements IForme {

    /**
     * La position du texte (point d'ancrage, généralement le centre ou le
     * bas-gauche selon l'alignement).
     */
    private Point position;

    /** La taille de la police de caractères. */
    private double fontSize;

    /** Le contenu textuel à afficher. */
    private String texte;

    /** La couleur de remplissage du texte (par défaut "black"). */
    private String couleur = "black";

    /** L'angle de rotation du texte en degrés. */
    private int angle = 0;

    /**
     * Construit un nouvel objet Texte.
     *
     * @param x        La coordonnée X de la position du texte.
     * @param y        La coordonnée Y de la position du texte.
     * @param fontSize La taille de la police.
     * @param texte    La chaîne de caractères à afficher.
     */
    public Texte(double x, double y, double fontSize, String texte) {
        this(new Point(x, y), fontSize, texte);
    }

    public Texte(Point position, double fontSize, String texte) {
        this.position = position;
        this.fontSize = fontSize;
        this.texte = texte;
    }

    /**
     * Retourne le point de référence du texte.
     *
     * @return Le point de position du texte.
     */
    @Override
    public Point centre() {
        return new Point(this.position.x()+(this.largeur()/2), this.position.y());
    }

    /**
     * Colorie le texte.
     * <p>
     * Modifie la couleur de remplissage et de contour du texte.
     * Si plusieurs couleurs sont fournies, seule la première est utilisée.
     * </p>
     *
     * @param couleurs La ou les couleurs à appliquer.
     * @return L'instance courante de Texte (this).
     */
    @Override
    public IForme colorier(String... couleurs) {
        if (couleurs.length > 0) {
            this.couleur = couleurs[0];
        }
        return this;
    }

    /**
     * Déplace le texte selon un vecteur (dx, dy).
     *
     * @param dx Le déplacement en X.
     * @param dy Le déplacement en Y.
     * @return L'instance courante de Texte déplacée.
     */
    @Override
    public IForme deplacer(double dx, double dy) {
        this.position = position.plus(dx, dy);
        return this;
    }

    /**
     * Fournit une description textuelle de l'objet Texte.
     *
     * @param n Le niveau d'indentation pour l'affichage hiérarchique.
     * @return Une chaîne décrivant le texte, sa position et son contenu.
     */
    @Override
    public String description(int n) {
        String spaces = "";
        for (int i = 0; i < n; i++) {
            spaces += "  ";
        }
        return spaces + "Texte: " + texte + " à (" + position.x() + "," + position.y() + ")";
    }

    /**
     * Crée une copie (clone) de l'objet Texte courant.
     *
     * @return Une nouvelle instance de Texte avec les mêmes propriétés.
     */
    @Override
    public IForme dupliquer() {
        Texte t = new Texte(position.x(), position.y(), fontSize, texte);
        t.colorier(couleur);
        return t;
    }

    /**
     * Génère la représentation SVG du texte.
     * <p>
     * Le format généré inclut les attributs x, y, font-size, text-anchor="middle",
     * fill, stroke, et potentiellement transform pour la rotation.
     * </p>
     *
     * @return Une chaîne contenant la balise SVG &lt;text&gt;.
     */
    @Override
    public String enSVG() {
        return String.format(
            Locale.US,
            "<text x=\"%f\" y=\"%f\" font-size=\"%f\" fill=\"%s\" stroke=\"%s\">%s</text>",
            position.x(),
            position.y(),
            fontSize,
            couleur,
            couleur,
            escapeXML(texte)
        );
    }

    private static String escapeXML(String text) {
    return text
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;");
}

    /**
     * Retourne la hauteur approximative du texte (basée sur la taille de police).
     *
     * @return La hauteur du texte.
     */
    @Override
    public double hauteur() {
        return fontSize;
    }

    /**
     * Retourne la largeur approximative du texte.
     * <p>
     * Note : Il s'agit d'une estimation grossière car la largeur réelle dépend de
     * la police utilisée par le rendu SVG.
     * </p>
     *
     * @return La largeur estimée.
     */
    @Override
    public double largeur() {
        // Estimation grossière : largeur moyenne d'un caractère * nombre de caractères
        return fontSize * 0.6 * texte.length();
    }

    /**
     * Redimensionne le texte.
     * <p>
     * La taille de la police est multipliée par le facteur d'échelle en X (px).
     * </p>
     *
     * @param px Le facteur d'échelle en X (utilisé pour la taille de police).
     * @param py Le facteur d'échelle en Y (ignoré pour conserver les proportions du
     *           texte).
     * @return L'instance courante de Texte redimensionnée.
     */
    @Override
    public IForme redimensionner(double px, double py) {
        this.fontSize = this.fontSize * px;
        return this;
    }

    /**
     * Tourne le texte d'un angle donné.
     * <p>
     * La rotation est appliquée autour du point de référence du texte.
     * </p>
     *
     * @param angle L'angle de rotation en degrés (sens horaire).
     * @return L'instance courante de Texte tournée.
     */
    @Override
    public IForme tourner(int angle) {
        this.angle += angle;
        return this;
    }

}
