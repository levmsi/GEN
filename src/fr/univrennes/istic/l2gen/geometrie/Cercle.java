package fr.univrennes.istic.l2gen.geometrie;

public class Cercle implements IForme {
    private Point centre;
    private double rayon;

    public Cercle(double x, double y, double r) {
        centre = new Point(x, y);
        rayon = r;
    }

    public Cercle(Point p, double r) {
        centre = p;
        rayon = r;
    }

    @Override
    public Point centre() {
        return new Point(centre.x(), centre.y());
    }

    
    @Override
    public String description(int indentation) {
        String espaces = "";
        for(int i=0; i < indentation; i++) {
            espaces += "  ";
        }
        return espaces + "Cercle centre=" + centre().x() + "," + centre().y() + " r=" + largeur() / 2;

    }

    @Override
    public double hauteur() {
        return rayon * 2;
    }

    @Override
    public double largeur() {
        return rayon * 2;
    }

    
    public void deplacer(double x, double y) {
        centre = new Point(centre.x() + x, centre.y() + y);
    }

   
    public IForme dupliquer() {
        return new Cercle(centre, rayon);
    }

  
    public void redimensionner(double x, double y) {
        rayon = Math.min(x, y);
    }
}