package fr.univrennes.istic.l2gen.geometrie;

public class Secteur implements IForme {
    private Point centre;
    private double rayon;
    private String couleur = "black";
    private double angle;
    private double arc;
    private String couleur = "white";

    public Secteur(double x, double y, double rayon, double angleDebut, double arc) {
        this.centre = new Point(x, y);
        this.rayon = rayon;
        this.angle = angle;
        this.arc = arc;
    }

    @Override
    public String description(int indentation) {
        // On crée les espaces d'indentation (2 espaces par niveau)
        String prefixe = "  ".repeat(indentation);

        // On construit la chaîne EXACTE attendue par le test
        // %d pour les entiers, %.1f pour une décimale
        return String.format("%sSecteur centre=%d,%d r=%.1f Angle=%.1f Arc=%.1f",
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colorier'");
    }

    @Override
    public IForme deplacer(double dx, double dy) {
         centre = new Point(centre.x() + dx, centre.y() + dy);
        return this;
    }

    @Override
    public IForme dupliquer() {
        Secteur copie = new Secteur(centre.x(), centre.y(), rayon, angle, arc);
        copie.colorier(this.couleur);
        return copie;
    }

    @Override
    public String enSVG() {
        double cx = centre.x();
        double cy = centre.y();

        // Calcul des coordonnées du premier point (angle de départ)
        double x1 = cx + rayon * Math.cos(Math.toRadians(angle));
        double y1 = cy + rayon * Math.sin(Math.toRadians(angle));

        // Calcul des coordonnées du deuxième point (angle + arc)
        double x2 = cx + rayon * Math.cos(Math.toRadians(angle + arc));
        double y2 = cy + rayon * Math.sin(Math.toRadians(angle + arc));

        // Déterminer si l'arc est supérieur à 180 degrés (large-arc-flag)
        int largeArcFlag = (arc > 180) ? 1 : 0;

        // Construction de la chaîne SVG
        return String.format(
                "<path d=\"M %.1f %.1f L %.1f %.1f A %.1f %.1f 0 %d 1 %.1f %.1f Z\" fill=\"%s\" stroke=\"black\" />",
                cx, cy, x1, y1, rayon, rayon, largeArcFlag, x2, y2, couleur);
    }

    @Override
    public double hauteur() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'hauteur'");
    }

    @Override
    public double largeur() {
        return Math.max(rayon, (2 *  Math.PI * rayon) * angle / 360 );
    }

    @Override
    public IForme redimensionner(double px, double py) {
        this.deplacer(this.centre.x()*px, this.centre.y()*py);
    }

    @Override
    public IForme tourner(int angle) {
        this.angle += angle;
        return this;
    }


}