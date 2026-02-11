package fr.univrennes.istic.l2gen.geometrie;

public class Secteur implements IForme {
    private Point centre;
    private double rayon;
    private String couleur = "black";
    private double angle;
    private double arc;

    public Secteur(double x, double y, double rayon, double angleDebut, double arc) {
        this.centre = new Point(x, y);
        this.rayon = rayon;
        this.angle = angle;
        this.arc = arc;
    }

    @Override
    public String description(int indentation) {
        String tab = "  ".repeat(indentation);
        return String.format("%sSecteur centre=%d,%d r=%.1f Angle=%.1f Arc=%.1f",
                tab, (int) centre.x(), (int) centre.y(), rayon, this.angle, arc);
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deplacer'");
    }

    @Override
    public IForme dupliquer() {
        Secteur copie = new Secteur(centre.x(), centre.y(), rayon, angle, arc);
        copie.colorier(this.couleur);
        return copie;
    }

    @Override
    public String enSVG() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'enSVG'");
    }

    @Override
    public double hauteur() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'hauteur'");
    }

    @Override
    public double largeur() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'largeur'");
    }

    @Override
    public IForme redimensionner(double px, double py) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'redimensionner'");
    }

}