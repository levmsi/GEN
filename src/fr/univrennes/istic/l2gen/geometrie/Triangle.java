package fr.univrennes.istic.l2gen.geometrie;

public class Triangle implements IForme {

    private Point p1;
    private Point p2;
    private Point p3;

    public Triangle(Point p1, Point p2, Point p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    public Triangle(double x1, double y1, double x2, double y2, double x3, double y3) {
        this.p1 = new Point(x1, y1);
        this.p2 = new Point(x2, y2);
        this.p3 = new Point(x3, y3);
    }

    @Override
    public Point centre() {
        double moyX = (p1.x() + p2.x() + p3.x()) / 3.0;
        double moyY = (p1.y() + p2.y() + p3.y()) / 3.0;
        return new Point(moyX, moyY);
    }

    @Override
    public String description(int indentation) {
        String spaces = "";
        for (int i = 0; i < indentation; i++) {
            spaces += "  ";
        }
        return spaces + "Triangle " + p1.x() + "," + p1.y() + " " + p2.x() + "," + p2.y() + " " + p3.x() + "," + p3.y();
    }

    public String description() {
        return description(0);
    }

    @Override
    public double largeur() {
        double minX = Math.min(p1.x(), Math.min(p2.x(), p3.x()));
        double maxX = Math.max(p1.x(), Math.max(p2.x(), p3.x()));
        return maxX - minX;
    }

    @Override
    public double hauteur() {
        double minY = Math.min(p1.y(), Math.min(p2.y(), p3.y()));
        double maxY = Math.max(p1.y(), Math.max(p2.y(), p3.y()));
        return maxY - minY;
    }

    @Override
    public IForme deplacer(double dx, double dy) {
        return new Triangle(
                this.p1.plus(dx, dy),
                this.p2.plus(dx, dy),
                this.p3.plus(dx, dy));
    }

    @Override
    public IForme dupliquer() {
        return new Triangle(p1, p2, p3);
    }

    @Override
    public IForme redimensionner(double px, double py) {
        return new Triangle(
                new Point(p1.x() * px, p1.y() * py),
                new Point(p2.x() * px, p2.y() * py),
                new Point(p3.x() * px, p3.y() * py));
    }

    @Override
    public String enSVG() {
        StringBuilder sb = new StringBuilder();
        sb.append("<polygon points=\"");
        sb.append(p1.x()).append(" ").append(p1.y()).append(" ");
        sb.append(p2.x()).append(" ").append(p2.y()).append(" ");
        sb.append(p3.x()).append(" ").append(p3.y());
        sb.append("\" fill=\"white\" stroke=\"black\"/>");
        return sb.toString();
    }

    @Override
    public IForme colorier(String... couleurs) {
        return null;
    }
}