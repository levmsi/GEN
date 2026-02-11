package fr.univrennes.istic.l2gen.geometrie;

public class Secteur implements IForme
{
    private Point centre;
    private double rayon;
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
        tab, (int)centre.x(), (int)centre.y(), rayon, angle, arc);
}

}