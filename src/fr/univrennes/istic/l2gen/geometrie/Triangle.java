package fr.univrennes.istic.l2gen.geometrie;

/**
 * Représente une forme géométrique de type Triangle.
 * Un triangle est défini par trois points (sommets) dans un plan 2D.
 * Cette classe implémente l'interface IForme.
 */
public class Triangle implements IForme {

    /** Le premier sommet du triangle. */
    private Point p1;
    /** Le deuxième sommet du triangle. */
    private Point p2;
    /** Le troisième sommet du triangle. */
    private Point p3;
    /** La couleur de remplissage du triangle (par défaut "white"). */
    private String couleur = "white";
    private String couleurTrait = "black";

    private int angle = 0;

    /**
     * Construit un nouveau Triangle à partir de trois objets Point existants.
     *
     * @param p1 Le premier point (sommet).
     * @param p2 Le deuxième point (sommet).
     * @param p3 Le troisième point (sommet).
     */
    public Triangle(Point p1, Point p2, Point p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    /**
     * Construit un nouveau Triangle à partir des coordonnées (double) de ses trois sommets.
     *
     * @param x1 La coordonnée X du premier sommet.
     * @param y1 La coordonnée Y du premier sommet.
     * @param x2 La coordonnée X du deuxième sommet.
     * @param y2 La coordonnée Y du deuxième sommet.
     * @param x3 La coordonnée X du troisième sommet.
     * @param y3 La coordonnée Y du troisième sommet.
     */
    public Triangle(double x1, double y1, double x2, double y2, double x3, double y3) {
        this.p1 = new Point(x1, y1);
        this.p2 = new Point(x2, y2);
        this.p3 = new Point(x3, y3);
        this.couleur = "white";
    }

    /**
     * Calcule le centre géométrique (barycentre) du triangle.
     * C'est la moyenne arithmétique des coordonnées des trois sommets.
     *
     * @return Un nouveau Point représentant le centre du triangle.
     */
    @Override
    public Point centre() {
        double moyX = (p1.x() + p2.x() + p3.x()) / 3.0;
        double moyY = (p1.y() + p2.y() + p3.y()) / 3.0;
        return new Point(moyX, moyY);
    }

    /**
     * Fournit une description textuelle du triangle avec une indentation spécifique.
     * Format : "Triangle x1,y1 x2,y2 x3,y3".
     *
     * @param indentation Le niveau d'indentation (nombre de tabulations ou double-espaces).
     * @return La chaîne de caractères décrivant le triangle.
     */
    @Override
    public String description(int indentation) {
        String spaces = "";
        for (int i = 0; i < indentation; i++) {
            spaces += "  ";
        }
        return spaces + "Triangle " + p1.x() + "," + p1.y() + " " + p2.x() + "," + p2.y() + " " + p3.x() + "," + p3.y() + ", angle=" + this.angle;
    }

    /**
     * Méthode utilitaire pour obtenir la description sans indentation.
     * Appelle {@link #description(int)} avec une valeur de 0.
     *
     * @return La description du triangle sans espaces initiaux.
     */
    public String description() {
        return description(0);
    }

    /**
     * Calcule la largeur totale de la boîte englobante du triangle.
     * Correspond à la différence entre la coordonnée X maximale et minimale.
     *
     * @return La largeur du triangle.
     */
    @Override
    public double largeur() {
        double minX = Math.min(p1.x(), Math.min(p2.x(), p3.x()));
        double maxX = Math.max(p1.x(), Math.max(p2.x(), p3.x()));
        return maxX - minX;
    }

    /**
     * Calcule la hauteur totale de la boîte englobante du triangle.
     * Correspond à la différence entre la coordonnée Y maximale et minimale.
     *
     * @return La hauteur du triangle.
     */
    @Override
    public double hauteur() {
        double minY = Math.min(p1.y(), Math.min(p2.y(), p3.y()));
        double maxY = Math.max(p1.y(), Math.max(p2.y(), p3.y()));
        return maxY - minY;
    }

    /**
     * Déplace le triangle selon un vecteur (dx, dy).
     * Cette méthode renvoie une nouvelle instance de Triangle (Immutabilité).
     *
     * @param dx Le déplacement en X.
     * @param dy Le déplacement en Y.
     * @return Une nouvelle forme (Triangle) déplacée.
     */
    @Override
    public IForme deplacer(double dx, double dy) {
        // On crée un NOUVEAU triangle au lieu de modifier "this"
        Triangle t = new Triangle(
            this.p1.plus(new Point(dx, dy)),
            this.p2.plus(new Point(dx, dy)),
            this.p3.plus(new Point(dx, dy))
        );
        // On transfère ses propriétés
        t.couleur = this.couleur;
        t.couleurTrait = this.couleurTrait;
        t.angle = this.angle;
        return t;
    }

    /**
     * Crée une copie exacte (clone) du triangle actuel.
     *
     * @return Une nouvelle instance de Triangle identique à l'original.
     */
    @Override
    public IForme dupliquer() {
        Triangle t = new Triangle(p1, p2, p3);
        t.colorier(this.couleur);
        return t;
    }

    /**
     * Redimensionne le triangle en multipliant les coordonnées par des facteurs d'échelle.
     * Cette méthode renvoie une nouvelle instance redimensionnée.
     *
     * @param px Le facteur d'échelle en X.
     * @param py Le facteur d'échelle en Y.
     * @return Une nouvelle forme (Triangle) redimensionnée.
     */
    @Override
    public IForme redimensionner(double px, double py) {
        Triangle t = new Triangle(
                new Point(p1.x() * px, p1.y() * py),
                new Point(p2.x() * px, p2.y() * py),
                new Point(p3.x() * px, p3.y() * py));
        t.colorier(this.couleur);
        return t;
    }

    /**
     * Génère le code SVG représentant le triangle.
     * Utilise la balise <polygon> avec les attributs de remplissage et de contour par défaut.
     *
     * @return Une chaîne de caractères contenant la balise XML SVG.
     */
    @Override
    public String enSVG() {
        StringBuilder sb = new StringBuilder();
        sb.append("<polygon points=\"");
        sb.append(p1.x()).append(" ").append(p1.y()).append(" ");
        sb.append(p2.x()).append(" ").append(p2.y()).append(" ");
        sb.append(p3.x()).append(" ").append(p3.y());
        if(this.angle != 0) {
            sb.append("transform=rotate(" + this.angle + ")");
        }
        sb.append("\" fill=\"" + this.couleur + "\" stroke=\"" + couleurTrait + "\"/>");
        return sb.toString();
    }

    /**
     * (Optionnel) Permet de changer la couleur de la forme.
     *
     * @param couleurs Liste variable d'arguments pour les couleurs.
     * @return null car non implémenté pour le moment.
     */
    @Override
    public IForme colorier(String... couleurs) {
        // On crée une copie pour l'immutabilité
        Triangle t = new Triangle(this.p1, this.p2, this.p3);
        t.angle = this.angle;
        t.couleur = this.couleur; 
        t.couleurTrait = this.couleurTrait;

        // On applique les nouvelles couleurs si elles sont fournies
        if (couleurs.length > 0) {
            t.couleur = couleurs[0];
        }
        if (couleurs.length > 1) {
            t.couleurTrait = couleurs[1];
        }
        return t;
    }

    @Override 
    public IForme tourner(int angle) {
        this.angle = angle;
        return this;
    }

}