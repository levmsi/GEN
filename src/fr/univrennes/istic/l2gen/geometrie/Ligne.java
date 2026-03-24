package fr.univrennes.istic.l2gen.geometrie;

import java.util.List;
import java.util.ArrayList;

/**
 * La classe Ligne représente une ligne brisée constituée d'une liste de Points
 * reliés en séquence.
 * Elle implémente l'interface IForme pour permettre la manipulation
 * géométrique.
 */
public class Ligne implements IForme {
    private List<Point> ligne;
    private int angle = 0;
    private String couleur = "black"; 

    /**
     * Construit une nouvelle Ligne à partir d'une suite de coordonnées.
     * 
     * @param d Une suite de coordonnées (x1, y1, x2, y2, ...).
     */
    public Ligne(double... d) {
        this.ligne = new ArrayList<>();
        for (int i = 0; i < d.length - 1; i += 2) {
            Point p = new Point(d[i], d[i + 1]);
            ligne.add(p);
        }
    }

    /**
     * Ajoute un sommet à la ligne.
     * 
     * @param p Le point à ajouter.
     */
    public void ajouterSommet(Point p) {
        ligne.add(p);
    }

    /**
     * Ajoute un sommet à la ligne défini par ses coordonnées.
     * 
     * @param x La coordonnée X du point.
     * @param y La coordonnée Y du point.
     */
    public void ajouterSommet(double x, double y) {
        ligne.add(new Point(x, y));
    }

    /**
     * Calcule le centre géométrique de la ligne (barycentre des sommets).
     * 
     * @return Le point central.
     */
    @Override
    public Point centre() {
        if (ligne.isEmpty())
            return new Point(0, 0);

        double cumulX = 0;
        double cumulY = 0;
        for (int i = 0; i < ligne.size(); i++) {
            cumulX += ligne.get(i).x();
            cumulY += ligne.get(i).y();
        }
        return new Point(cumulX / ligne.size(), cumulY / ligne.size());
    }

    /**
     * Retourne une description textuelle de la ligne avec une indentation donnée.
     * 
     * @param i Le niveau d'indentation.
     * @return La description de la ligne.
     */
    @Override
    public String description(int i) {
        String descriLigne = "";
        for (int h = 0; h < i; h++) {
            descriLigne += " ";
        }
        descriLigne += "Ligne ";
        for (int j = 0; j < ligne.size(); j++) {
            descriLigne += ligne.get(j).toString() + " ";
        }
        descriLigne += "Angle=" + this.angle;
        return descriLigne;
    }

    /**
     * Retourne la liste des sommets constituant la ligne.
     * 
     * @return La liste des points.
     */
    public List<Point> getSommets() {
        return ligne;
    }

    /**
     * Calcule la hauteur totale de la ligne (différence entre Y max et Y min).
     * 
     * @return La hauteur.
     */
    @Override
    public double hauteur() {
        if (ligne.isEmpty())
            return 0;

        double yHaut = ligne.get(0).y();
        double yBas = ligne.get(0).y();

        for (int i = 1; i < ligne.size(); i++) {
            if (ligne.get(i).y() < yBas) {
                yBas = ligne.get(i).y();
            } else if (ligne.get(i).y() > yHaut) {
                yHaut = ligne.get(i).y();
            }
        }
        return Math.abs(yHaut - yBas);
    }

    /**
     * Calcule la largeur totale de la ligne (différence entre X max et X min).
     * 
     * @return La largeur.
     */
    @Override
    public double largeur() {
        if (ligne.isEmpty())
            return 0;

        double xDroite = ligne.get(0).x();
        double xGauche = ligne.get(0).x();

        // Correction : Utilisation de .x() au lieu de .y()
        for (int i = 1; i < ligne.size(); i++) {
            if (ligne.get(i).x() < xGauche) {
                xGauche = ligne.get(i).x();
            } else if (ligne.get(i).x() > xDroite) {
                xDroite = ligne.get(i).x();
            }
        }
        return Math.abs(xDroite - xGauche);
    }

    /**
     * Colorie la forme. (Non spécifié pour Ligne, retourne l'instance courante).
     * 
     * @param couleurs Les couleurs à appliquer.
     * @return L'instance courante de la forme.
     */
    @Override
    public IForme colorier(String... couleurs) {
        if (couleurs != null && couleurs.length > 0) {
            this.couleur = couleurs[0];
        }
        return this;
    }

    /**
     * Déplace la ligne de dx et dy.
     * Le déplacement modifie les coordonnées de tous les sommets de la ligne.
     * 
     * @param dx Le déplacement en X.
     * @param dy Le déplacement en Y.
     * @return L'instance courante de la forme déplacée.
     */
    @Override
    public IForme deplacer(double dx, double dy) {
        for (int i = 0; i < ligne.size(); i++) {
            ligne.set(i, ligne.get(i).plus(dx, dy));
        }
        return this;
    }

    /**
     * Crée une copie (duplication) de la ligne courante.
     * La nouvelle ligne contient une copie des sommets de l'originale.
     * 
     * @return Une nouvelle instance de Ligne identique à l'originale.
     */
    @Override
    public IForme dupliquer() {
        Ligne copie = new Ligne();
        for (Point p : this.ligne) {
            copie.ajouterSommet(new Point(p.x(), p.y()));
        }
        return copie;
    }

    /**
     * Génère la représentation SVG de la ligne.
     * Produit une balise <polyline> avec les attributs points, fill et stroke.
     * 
     * @return Une chaîne de caractères contenant le code SVG.
     */
    @Override
    public String enSVG() {
        StringBuilder sb = new StringBuilder();
        sb.append("<polyline points=\"");
        for (int i = 0; i < ligne.size(); i++) {
            Point p = ligne.get(i);
            sb.append(p.x()).append(" ").append(p.y());
            if (i < ligne.size() - 1) {
                sb.append(" ");
            }
        }
        sb.append("\" fill=\"none\" stroke=\"" + this.couleur + "\"/>");
        // Note: fill="none" est souvent préférable pour une ligne simple,
        // mais le TP demande peut-être fill="white". Adaptez selon le sujet.
        return sb.toString();
    }

    /**
     * Redimensionne la ligne par rapport à son centre.
     * Chaque point est rapproché ou éloigné du centre selon les facteurs px et py.
     * 
     * @param px Le facteur de redimensionnement en X.
     * @param py Le facteur de redimensionnement en Y.
     * @return L'instance courante de la forme redimensionnée.
     */
    @Override
    public IForme redimensionner(double px, double py) {
        Point centre = this.centre();
        for (int i = 0; i < ligne.size(); i++) {
            Point p = ligne.get(i);
            // Formule de l'homothétie centrée : C + (P - C) * facteur
            double newX = centre.x() + (p.x() - centre.x()) * px;
            double newY = centre.y() + (p.y() - centre.y()) * py;
            ligne.set(i, new Point(newX, newY));
        }
        return this;
    }

    /**
     * Applique une rotation à la ligne.
     * Cette méthode met à jour l'attribut angle de la forme en y ajoutant la valeur
     * passée en paramètre.
     * Concrètement, cela modifie la description de la forme pour inclure
     * "Angle=xxx".
     *
     * @param angle L'angle de rotation en degrés à ajouter à l'angle courant.
     * @return L'instance courante de la Ligne (this) pour permettre le chaînage
     *         d'instructions.
     */
    @Override
    public IForme tourner(int angle) {
        this.angle += angle;
        return this;
    }

    /**
     * Récupère l'angle de rotation actuel de la forme.
     * 
     * @return L'angle en degrés.
     */
    public int getAngle() {
        return this.angle;
    }
}
