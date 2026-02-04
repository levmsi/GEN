package fr.univrennes.istic.l2gen.geometrie;
import java.util.ArrayList;

public class Polygone implements IForme{
    private ArrayList<Point> points;

    @Override
    public Point centre() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'centre'");
    }

    @Override
    public String description(int n) {
        String str = "";
        for (int index = 0; index < n; index++) {
            str += "  ";
        }
        str += "Le Polygone est une forme à nombre de côté variable et nombre de sommet variable";
        return str;
    }

    @Override
    public double hauteur() {
        double maxY = this.points.getFirst().y();
        double minY = this.points.getFirst().y();
        for (Point point : points) {
            if (maxY < point.y()) {
                maxY = point.y();
            }
            if (minY > point.y()) {
                minY = point.y();
            }
        }
        return Math.abs(maxY-minY);
    }

    @Override
    public double largeur() {
        double maxX = this.points.getFirst().x();
        double minX = this.points.getFirst().x();
        for (Point point : points) {
            if (maxX < point.x()) {
                maxX = point.x();
            }
            if (minX > point.x()) {
                minX = point.x();
            }
        }
        return Math.abs(maxX-minX);
    }

    public Polygone(double... s){
        this.points = new ArrayList<>();
        for (int i = 0; i < s.length; i += 2) {
            this.points.add(new Point(i, i+1));
        }
    }
    
    public void ajouterSommet(Point p){
        this.points.add(p);
    }
    public void ajouterSommet(double x, double y){
        this.points.add(new Point(x, y));
    }
}
