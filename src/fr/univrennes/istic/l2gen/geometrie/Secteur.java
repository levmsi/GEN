package fr.univrennes.istic.l2gen.geometrie;

import java.util.Locale;

public class Secteur implements IForme {
    private final Point centre;
    private final double rayon;
    private String couleur = "white"; 
    private String couleurTrait = "black";
    private double angle; // Retrait du final pour permettre la rotation ou le clonage
    private double arc;

    public Secteur(double x, double y, double rayon, double angle, double arc) {
        this(new Point(x, y), rayon, angle, arc);
    
    }

    public Secteur(Point p, double rayon, double angle, double arc) {
        this.centre = p;
        this.rayon = rayon;
        this.angle = angle;
        this.arc = arc;
    }

    @Override
    public String description(int indentation) {
        String prefixe = "  ".repeat(indentation);
        return String.format(Locale.US, "%sSecteur centre=%d,%d r=%.1f Angle=%.1f Arc=%.1f",
                prefixe, (int) centre.x(), (int) centre.y(), rayon, angle, arc);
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
        Secteur nouveau = new Secteur(centre.x() + dx, centre.y() + dy, rayon, angle, arc);
        nouveau.colorier(this.couleur);
        return nouveau;
    }

    @Override
    public IForme dupliquer() {
        Secteur copie = new Secteur(centre.x(), centre.y(), rayon, angle, arc);
        copie.colorier(this.couleur); // Correction : on garde la couleur
        return copie;
    }

    @Override
    public IForme redimensionner(double px, double py) {
        // Note : On utilise souvent px pour le rayon. 
        // Si py est différent, ce n'est plus un secteur circulaire parfait.
        Secteur nouveau = new Secteur(centre.x() * px, centre.y() * py, rayon * px, angle, arc);
        nouveau.colorier(this.couleur);
        return nouveau;
    }

    @Override
    public IForme tourner(int angleAdditionnel) {
        // Correction de l'erreur final : on crée un nouveau secteur tourné
        Secteur nouveau = new Secteur(centre.x(), centre.y(), rayon, this.angle + angleAdditionnel, arc);
        nouveau.colorier(this.couleur);
        return nouveau;
    }

    @Override
    public String enSVG() {
        double cx = centre.x();
        double cy = centre.y();
        // Calcul des points de l'arc
        double x1 = cx + rayon * Math.cos(Math.toRadians(angle));
        double y1 = cy + rayon * Math.sin(Math.toRadians(angle));
        double x2 = cx + rayon * Math.cos(Math.toRadians(angle + arc));
        double y2 = cy + rayon * Math.sin(Math.toRadians(angle + arc));

        int largeArcFlag = (Math.abs(arc) > 180) ? 1 : 0;
        int sweepFlag = (arc > 0) ? 1 : 0;

        return String.format(Locale.US,
                "<path d=\"M %.2f %.2f L %.2f %.2f A %.2f %.2f 0 %d %d %.2f %.2f Z\" fill=\"%s\" stroke=\"%s\" />",
                cx, cy, x1, y1, rayon, rayon, largeArcFlag, sweepFlag, x2, y2, couleur, couleurTrait);
    }

    @Override
    public double hauteur() { return rayon * 2; }

    @Override
    public double largeur() { return rayon * 2; }

    public double getAngle() { return angle; }
    public double getArc() { return arc; }
    public String getCouleur() {
        return this.couleur;
    }
}
