package fr.univrennes.istic.l2gen.geometrie;

public class Triangle implements IForme {

    // Les 3 sommets du triangle
    private Point p1;
    private Point p2;
    private Point p3;

    // Constructeur 1 : À partir de 3 objets Point
    public Triangle(Point p1, Point p2, Point p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    // Constructeur 2 : À partir de 6 coordonnées
    public Triangle(double x1, double y1, double x2, double y2, double x3, double y3) {
        this.p1 = new Point(x1, y1);
        this.p2 = new Point(x2, y2);
        this.p3 = new Point(x3, y3);
    }

    // --- Implémentation du Contrat IForme ---

    @Override
    public Point centre() {
        // Le centre est la moyenne des coordonnées (barycentre)
        double moyX = (p1.x() + p2.x() + p3.x()) / 3.0;
        double moyY = (p1.y() + p2.y() + p3.y()) / 3.0;
        return new Point(moyX, moyY);
    }

    @Override
    public String description(int indentation) {
        // Format: "Triangle x1,y1 x2,y2 x3,y3" avec indentation
        String spaces = "";
        for (int i = 0; i < indentation; i++) {
            spaces += "  "; // 2 espaces par cran d'indentation
        }
        
        // Note: Java affiche les doubles avec .0 par défaut (ex: 128.0), c'est correct.
        return spaces + "Triangle " + 
               p1.x() + "," + p1.y() + " " + 
               p2.x() + "," + p2.y() + " " + 
               p3.x() + "," + p3.y();
    }

    @Override
    public double largeur() {
        // Différence entre le X max et le X min
        double minX = Math.min(p1.x(), Math.min(p2.x(), p3.x()));
        double maxX = Math.max(p1.x(), Math.max(p2.x(), p3.x()));
        return maxX - minX;
    }

    @Override
    public double hauteur() {
        // Différence entre le Y max et le Y min
        double minY = Math.min(p1.y(), Math.min(p2.y(), p3.y()));
        double maxY = Math.max(p1.y(), Math.max(p2.y(), p3.y()));
        return maxY - minY;
    }

    @Override
    public void deplacer(double dx, double dy) {
        // Déplace chaque point
        // On suppose que Point.plus retourne un nouveau point (immuable)
        this.p1 = this.p1.plus(dx, dy);
        this.p2 = this.p2.plus(dx, dy);
        this.p3 = this.p3.plus(dx, dy);
    }

    @Override
    public IForme dupliquer() {
        // Retourne une nouvelle instance indépendante
        return new Triangle(p1, p2, p3);
    }

    @Override
    public void redimensionner(double px, double py) {
        // Multiplication des coordonnées par les facteurs px et py (Mise à l'échelle)
        // Cette approche simple (homothétie centrée en 0,0) est suffisante pour ce TP
        this.p1 = new Point(p1.x() * px, p1.y() * py);
        this.p2 = new Point(p2.x() * px, p2.y() * py);
        this.p3 = new Point(p3.x() * px, p3.y() * py);
    }

    @Override
    public String description() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'description'");
    }

}