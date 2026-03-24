package fr.univrennes.istic.l2gen.geometrie;

import java.util.ArrayList;
import java.util.List;

/**
 * La classe Polygone représente une forme géométrique fermée définie par une
 * liste de sommets (Points).
 * [cite_start]Elle implémente l'interface IForme[cite: 303].
 */
public class Polygone implements IForme {
    private ArrayList<Point> points;
    private String couleur = "white";
    private String couleurTrait = "black";


    /**
     * Calcule le centre géométrique du polygone.
     * [cite_start]Le centre est défini comme la moyenne des coordonnées x et y de
     * tous les sommets[cite: 304, 312].
     * * @return Le point central du polygone.
     */
    @Override
    public Point centre() {
        double sommeX = 0;
        double sommeY = 0;
        if (points.isEmpty()) {
            return new Point(0, 0);
        }
        for (Point p : points) {
            sommeX += p.x();
            sommeY += p.y();
        }
        return new Point(sommeX / points.size(), sommeY / points.size());
    }

    /**
     * [cite_start]Retourne une description textuelle du polygone avec une
     * indentation donnée[cite: 329].
     * * @param n Le niveau d'indentation.
     * 
     * @return La description du polygone.
     */
    @Override
    public String description(int n) {
        String str = "";
        for (int index = 0; index < n; index++) {
            str += "  ";
        }
        str += "Le Polygone est une forme à nombre de côté variable et nombre de sommet variable";
        return str;
    }

    /**
     * [cite_start]Calcule la hauteur totale du polygone (différence entre Y max et
     * Y min)[cite: 314].
     * * @return La hauteur.
     */
    @Override
    public double hauteur() {
        double maxY = this.points.getFirst().y();
        double minY = this.points.getFirst().y();
        for (Point point : points) {
            if (maxY < point.y()) {
                maxY = point.y();
            }
            if (minY > point.y()) {
                minY = point.y();
            }
        }
        return Math.abs(maxY - minY);
    }

    /**
     * [cite_start]Calcule la largeur totale du polygone (différence entre X max et
     * X min)[cite: 315].
     * * @return La largeur.
     */
    @Override
    public double largeur() {
        double maxX = this.points.getFirst().x();
        double minX = this.points.getFirst().x();
        for (Point point : points) {
            if (maxX < point.x()) {
                maxX = point.x();
            }
            if (minX > point.x()) {
                minX = point.x();
            }
        }
        return Math.abs(maxX - minX);
    }

    /**
     * Construit un Polygone à partir d'une suite de valeurs double.
     * Note: La logique interne fournie utilise les indices pour créer les points.
     * * @param s Une suite de valeurs (non utilisées directement pour les
     * coordonnées dans l'implémentation actuelle).
     * @throws Exception 
     */
    public Polygone(double... s) throws Exception {
        if (s.length % 2 == 1 && s.length != 0) {
            throw new IllegalArgumentException("il doit y avoir un x et un y");
        }
        this.points = new ArrayList<>();
        for (int i = 0; i < s.length; i += 2) {
            this.points.add(new Point(s[i], s[i + 1]));
        }
    }

    /**
     * [cite_start]Ajoute un sommet au polygone[cite: 318].
     * * @param p Le point à ajouter.
     */
    public void ajouterSommet(Point p) {
        this.points.add(p);
    }

    /**
     * [cite_start]Ajoute un sommet au polygone défini par ses coordonnées[cite:
     * 319].
     * * @param x La coordonnée X.
     * 
     * @param y La coordonnée Y.
     */
    public void ajouterSommet(double x, double y) {
        this.points.add(new Point(x, y));
    }

    /**
     * [cite_start]Retourne la liste des sommets du polygone[cite: 322].
     * * @return Une liste de points.
     */
    public List<Point> getSommets() {
        return points;
    }

    /**
     * Colorie la forme (non implémenté spécifiquement, retourne l'objet courant).
     * * @param couleurs Les couleurs à appliquer.
     * 
     * @return L'instance courante du polygone.
     */
    @Override
    public IForme colorier(String... couleurs) {
        if (couleurs.length > 0) {
            this.couleur = couleurs[0];
        }
        return this;
    }

    /**
     * [cite_start]Déplace le polygone selon un vecteur (dx, dy)[cite: 338].
     * * @param dx Le déplacement en X.
     * 
     * @param dy Le déplacement en Y.
     * @return L'instance courante du polygone déplacé.
     */
    @Override
    public IForme deplacer(double dx, double dy) {
        for (int i = 0; i < points.size(); i++) {
            points.set(i, points.get(i).plus(dx, dy));
        }
        return this;
    }

    /**
     * [cite_start]Crée une copie profonde du polygone[cite: 338].
     * * @return Une nouvelle instance de Polygone identique à l'original.
     * @throws Exception 
     */
    @Override
    public IForme dupliquer() {
        Polygone copie;
        try {
            copie = new Polygone();
            copie.points.clear();
        for (Point p : this.points) {
            copie.ajouterSommet(new Point(p.x(), p.y()));
        }
        return copie;
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        // On vide la liste potentiellement créée par le constructeur par défaut si
        // nécessaire,
        // ou on utilise un constructeur vide s'il existait. Ici on réutilise la logique
        // d'ajout.
        // Le constructeur varargs ajoute des points par défaut, donc on réinitialise
        // proprement ou on crée une instance vide différemment.
        // Vu le constructeur existant, on va assumer qu'on peut manipuler la liste
        // directement ou créer une nouvelle instance propre.
        // Pour rester simple et sûr :
        return null;
    }

    /**
     * Génère la représentation SVG du polygone.
     * Format: <polygon points="x1 y1 x2 y2 ..." fill="white" stroke="black"/>
     * * @return Une chaîne de caractères contenant la balise SVG.
     */
    @Override
    public String enSVG() {
        StringBuilder sb = new StringBuilder();
        sb.append("<polygon points=\"");
        for (int i = 0; i < points.size(); i++) {
            Point p = points.get(i);
            sb.append(p.x()).append(" ").append(p.y());
            if (i < points.size() - 1) {
                sb.append(" ");
            }
        }
        sb.append("\" fill=\""+ couleur +"\" stroke=\"" + couleurTrait + "\"/>");
        return sb.toString();
    }

    /**
     * [cite_start]Redimensionne le polygone par rapport à son centre[cite: 338].
     * * @param px Le facteur de redimensionnement en X.
     * 
     * @param py Le facteur de redimensionnement en Y.
     * @return L'instance courante du polygone redimensionné.
     */
    @Override
    public IForme redimensionner(double px, double py) {
        Point centre = this.centre();
        for (int i = 0; i < points.size(); i++) {
            Point p = points.get(i);
            double nouveauX = centre.x() + (p.x() - centre.x()) * px;
            double nouveauY = centre.y() + (p.y() - centre.y()) * py;
            points.set(i, new Point(nouveauX, nouveauY));
        }
        return this;
    }

        /**
        * [cite_start]Tourne le polygone d'un angle donné autour de son centre[cite:
        * 338].
        * * @param angle L'angle de rotation en degrés.
        * @return L'instance courante du polygone tourné.
        */
    @Override
    public IForme tourner(int angle) {
        Point centre = this.centre();
        double rad = Math.toRadians(angle);
        for (int i = 0; i < points.size(); i++) {
            Point p = points.get(i);
            double x = p.x() - centre.x();
            double y = p.y() - centre.y();
            double newX = x * Math.cos(rad) - y * Math.sin(rad);
            double newY = x * Math.sin(rad) + y * Math.cos(rad);
            points.set(i, new Point(newX + centre.x(), newY + centre.y()));
        }
        return this;
    }
}