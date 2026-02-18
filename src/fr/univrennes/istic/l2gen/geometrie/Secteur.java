package fr.univrennes.istic.l2gen.geometrie;

import java.util.Locale;

public class Secteur implements IForme {
    private final Point centre;
    private final double rayon;
    private String couleur = "white"; // "white" pour passer testEnSVG
    private final double angle;
    private final double arc;

    public Secteur(double x, double y, double rayon, double angle, double arc) {
        this.centre = new Point(x, y);
        this.rayon = rayon;
        this.angle = angle;
        this.arc = arc;
    }

    @Override
    public String description(int indentation) {
        String prefixe = "  ".repeat(indentation);
        // Utilisation de Locale.FRANCE pour forcer la virgule (ex: 128,0) demandée par ton test
        return String.format(Locale.FRANCE, "%sSecteur centre=%d,%d r=%.1f Angle=%.1f Arc=%.1f",
                prefixe,
                (int) centre.x(),
                (int) centre.y(),
                rayon,
                angle,
                arc);
    }

    @Override
    public Point centre() {
        return new Point(centre.x(), centre.y());
    }

    @Override
    public IForme colorier(String... couleurs) {
        if (couleurs.length > 0) {
            this.couleur = couleurs[0];
        }
        return this;
    }

    @Override
    public IForme deplacer(double dx, double dy) {
<<<<<<< HEAD
        centre = new Point(centre.x() + dx, centre.y() + dy);
        return this;
=======
        // Retourne un NOUVEAU secteur pour l'immutabilité
        Secteur nouveau = new Secteur(centre.x() + dx, centre.y() + dy, rayon, angle, arc);
        nouveau.colorier(this.couleur);
        return nouveau;
>>>>>>> e4f93b9843e4f1dec1285ee3467c5c5e7c89546c
    }

    @Override
    public IForme dupliquer() {
        Secteur copie = new Secteur(centre.x(), centre.y(), rayon, angle, arc);
 
        return copie;
    }

    @Override
    public String enSVG() {
        double cx = centre.x();
        double cy = centre.y();
        double x1 = cx + rayon * Math.cos(Math.toRadians(angle));
        double y1 = cy + rayon * Math.sin(Math.toRadians(angle));
        double x2 = cx + rayon * Math.cos(Math.toRadians(angle + arc));
        double y2 = cy + rayon * Math.sin(Math.toRadians(angle + arc));

        int largeArcFlag = (Math.abs(arc) > 180) ? 1 : 0;
        int sweepFlag = (arc > 0) ? 1 : 0;

        // SVG utilise toujours le point "." pour les décimales, d'où Locale.US ici
        return String.format(Locale.US,
                "<path d=\"M %.1f %.1f L %.1f %.1f A %.1f %.1f 0 %d %d %.1f %.1f Z\" fill=\"%s\" stroke=\"black\" />",
                cx, cy, x1, y1, rayon, rayon, largeArcFlag, sweepFlag, x2, y2, couleur);
    }

    @Override
    public double hauteur() {
        return rayon * 2;
    }

    @Override
    public double largeur() {
<<<<<<< HEAD
        return Math.max(rayon, (2 * Math.PI * rayon) * angle / 360);
=======
        return rayon * 2;
>>>>>>> e4f93b9843e4f1dec1285ee3467c5c5e7c89546c
    }

    @Override
    public IForme redimensionner(double px, double py) {
        // Applique le facteur au centre ET au rayon comme attendu par le test
        Secteur nouveau = new Secteur(centre.x() * px, centre.y() * py, rayon * px, angle, arc);
        nouveau.colorier(this.couleur);
        return nouveau;
    }

    @Override
    public IForme tourner(int angle) {
        this.angle += angle;
        return this;
    }


    // Getters nécessaires pour testRedimensionner
    public double getAngle() { return angle; }
    public double getArc() { return arc; }
}