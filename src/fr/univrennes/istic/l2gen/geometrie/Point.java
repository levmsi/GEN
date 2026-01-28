package fr.univrennes.istic.l2gen.geometrie;
public class Point {
    private double x;
    private double y;
    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }
    public boolean equals(Object ob){
        return ob == this;
    }
    public Point plus(Point p){
        return new Point(p.x() + this.x, p.y() + this.y);
    }
    public Point plus(double x, double y){
        return new Point(x + this.x, y + this.y);
    }

    public double x(){
        return this.x;
    }

    public double y(){
        return this.y;
    }

}
