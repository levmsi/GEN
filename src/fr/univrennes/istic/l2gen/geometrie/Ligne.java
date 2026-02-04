package fr.univrennes.istic.l2gen.geometrie;

import java.util.ArrayList;
import java.util.List;

/**
<<<<<<< HEAD
 * La classe Ligne représente une ligne brisée constituée d'une liste de Points
 * reliés en séquence.
 * Elle implémente l'interface IForme pour permettre la manipulation
 * géométrique.
=======
 * Représente une ligne brisée (polyligne) constituée d'une suite de points.
>>>>>>> b82505a (feat : cercle svg)
 */
public class Ligne implements IForme {

<<<<<<< HEAD
    /**
     * Construit une nouvelle Ligne à partir d'une suite de coordonnées.
     * * @param d Une suite de coordonnées (x1, y1, x2, y2, ...).
=======
    private List<Point> ligne;
    /** La couleur du trait (par défaut "black"). */
    private String couleur = "black";

    /**
     * Construit une ligne à partir d'une suite de coordonnées.
     * * @param d Une suite de doubles (x1, y1, x2, y2, ...).
>>>>>>> b82505a (feat : cercle svg)
     */
    public Ligne(double... d) {
        this.ligne = new ArrayList<>();
        // Correction : On s'assure de ne pas dépasser le tableau et on utilise i+1
        for (int i = 0; i < d.length - 1; i += 2) {
            Point p = new Point(d[i], d[i+1]);
            ligne.add(p);
        }
    }

    /**
<<<<<<< HEAD
     * Ajoute un sommet à la ligne.
     * * @param p Le point à ajouter.
     */
=======
     * Constructeur privé pour la duplication.
     * @param points La liste des points à copier.
     */
    private Ligne(List<Point> points, String c) {
        this.ligne = new ArrayList<>();
        for(Point p : points) {
            this.ligne.add(new Point(p.x(), p.y()));
        }
        this.couleur = c;
    }

>>>>>>> b82505a (feat : cercle svg)
    public void ajouterSommet(Point p) {
        ligne.add(new Point(p.x(), p.y())); // Copie défensive recommandée
    }

    /**
     * Ajoute un sommet à la ligne défini par ses coordonnées.
     * * @param x La coordonnée X du point.
     * 
     * @param y La coordonnée Y du point.
     */
    public void ajouterSommet(double x, double y) {
        ligne.add(new Point(x, y));
    }

<<<<<<< HEAD
    /**
     * Calcule le centre géométrique de la ligne (barycentre des sommets).
     * * @return Le point central.
     */
=======
    public List<Point> getSommets() {
        return ligne; // Idéalement, retourner une copie ou une liste non modifiable
    }

>>>>>>> b82505a (feat : cercle svg)
    @Override
    public Point centre() {
        if (ligne.isEmpty()) return new Point(0,0);
        
        double cumulX = 0;
        double cumulY = 0;
        for (Point p : ligne) {
            cumulX += p.x();
            cumulY += p.y();
        }
        return new Point(cumulX / ligne.size(), cumulY / ligne.size());
    }

    /**
     * Retourne une description textuelle de la ligne avec une indentation donnée.
     * * @param i Le niveau d'indentation.
     * 
     * @return La description de la ligne.
     */
    @Override
    public String description(int i) {
        String descriLigne = "";
        for (int h = 0; h < i; h++) {
            descriLigne += "  "; // Correction : 2 espaces par niveau d'indentation
        }
        descriLigne += "Ligne";
        // On n'affiche pas tous les points pour ne pas surcharger, ou alors formatés :
        /* for (Point p : ligne) {
            descriLigne += " [" + p.x() + ";" + p.y() + "]";
        }
        */
        return descriLigne;
    }

<<<<<<< HEAD
    /**
     * Retourne la liste des sommets constituant la ligne.
     * * @return La liste des points.
     */
    public List<Point> getSommets() {
        return ligne;
    }

    /**
     * Calcule la hauteur totale de la ligne (différence entre Y max et Y min).
     * * @return La hauteur.
     */
=======
>>>>>>> b82505a (feat : cercle svg)
    @Override
    public double hauteur() {
        if (ligne.isEmpty()) return 0;
        
        double yHaut = ligne.get(0).y();
        double yBas = ligne.get(0).y();
        
        for (Point p : ligne) {
            if (p.y() < yBas) yBas = p.y();
            if (p.y() > yHaut) yHaut = p.y();
        }
        return Math.abs(yHaut - yBas);
    }

    /**
     * Calcule la largeur totale de la ligne (différence entre X max et X min).
     * * @return La largeur.
     */
    @Override
    public double largeur() {
        if (ligne.isEmpty()) return 0;

        // CORRECTION ICI : Vous utilisiez .y() au lieu de .x()
        double xDroite = ligne.get(0).x();
        double xGauche = ligne.get(0).x();
        
        for (Point p : ligne) {
            if (p.x() < xGauche) xGauche = p.x();
            if (p.x() > xDroite) xDroite = p.x();
        }
        return Math.abs(xDroite - xGauche);
    }

<<<<<<< HEAD
    /**
     * Colorie la forme. (Non spécifié pour Ligne, retourne l'instance courante).
     * * @param couleurs Les couleurs à appliquer.
     * 
     * @return L'instance courante de la forme.
     */
    @Override
    public IForme colorier(String... couleurs) {
        return this;
    }

    /**
     * Déplace la ligne de dx et dy.
     * Le déplacement modifie les coordonnées de tous les sommets de la ligne.
     * * @param dx Le déplacement en X.
     * 
     * @param dy Le déplacement en Y.
     * @return L'instance courante de la forme déplacée.
     */
    @Override
    public IForme deplacer(double dx, double dy) {
        for (int i = 0; i < ligne.size(); i++) {
            ligne.set(i, ligne.get(i).plus(dx, dy));
=======
 

    @Override
    public IForme deplacer(double x, double y) {
 
        List<Point> nouvelleLigne = new ArrayList<>();
        for (Point p : ligne) {
            nouvelleLigne.add(new Point(p.x() + x, p.y() + y));
        }
        this.ligne = nouvelleLigne;
        return this;
    }

    @Override
    public IForme redimensionner(double nouvelleLargeur, double nouvelleHauteur) {
        double lActuelle = largeur();
        double hActuelle = hauteur();
        
        // Éviter la division par zéro
        if (lActuelle == 0 || hActuelle == 0) return this;

        double ratioX = nouvelleLargeur / lActuelle;
        double ratioY = nouvelleHauteur / hActuelle;

        // On a besoin du point de référence (minX, minY) pour redimensionner correctement
        double minX = Double.MAX_VALUE;
        double minY = Double.MAX_VALUE;
        for(Point p : ligne) {
            if(p.x() < minX) minX = p.x();
            if(p.y() < minY) minY = p.y();
        }

        List<Point> nouvelleLigne = new ArrayList<>();
        for (Point p : ligne) {
            double nx = minX + (p.x() - minX) * ratioX;
            double ny = minY + (p.y() - minY) * ratioY;
            nouvelleLigne.add(new Point(nx, ny));
        }
        this.ligne = nouvelleLigne;
        return this;
    }

    @Override
    public IForme colorier(String... params) {
        if (params.length > 0) {
            this.couleur = params[0];
>>>>>>> b82505a (feat : cercle svg)
        }
        return this;
    }

<<<<<<< HEAD
    /**
     * Crée une copie (duplication) de la ligne courante.
     * La nouvelle ligne contient une copie des sommets de l'originale.
     * * @return Une nouvelle instance de Ligne identique à l'originale.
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
     * * @return Une chaîne de caractères contenant le code SVG.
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
        sb.append("\"\nfill=\"white\" stroke=\"black\"/>");
        return sb.toString();
    }

    /**
     * Redimensionne la ligne par rapport à son centre.
     * Chaque point est rapproché ou éloigné du centre selon les facteurs px et py.
     * * @param px Le facteur de redimensionnement en X.
     * 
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

=======
    @Override
    public IForme dupliquer() {
        return new Ligne(this.ligne, this.couleur);
    }

    @Override
    public String enSVG() {
        StringBuilder sb = new StringBuilder();
        // SVG pour une polyligne : <polyline points="x1,y1 x2,y2..." ... />
        sb.append("<polyline points=\"");
        for (Point p : ligne) {
            sb.append(p.x()).append(",").append(p.y()).append(" ");
        }
        // fill="none" car c'est une ligne, stroke prend la couleur
        sb.append("\" stroke=\"").append(couleur).append("\" fill=\"none\" />");
        return sb.toString();
    }
>>>>>>> b82505a (feat : cercle svg)
}