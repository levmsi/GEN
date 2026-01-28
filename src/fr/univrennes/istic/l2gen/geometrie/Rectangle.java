package fr.univrennes.istic.l2gen.geometrie;

public class Rectangle implements IForme {

    private Point centre;
    private double largeur;
    private double hauteur;

    public Rectangle(double x, double y, double largeur, double hauteur){
        this.centre = new Point(x, y);
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    public Rectangle(Point centre, double largeur, double hauteur){
        this.centre = centre;
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    @Override
    public String description(int indentation){
        String espaces = "";
        for(int i=0; i < indentation; i++) {
            espaces += "  ";
        }
        
        return espaces + "Rectangle Centre=" + centre.x() + "," + centre.y() 
               + " L=" + largeur + " H=" + hauteur;

    }

    @Override
    public Point centre(){
        return this.centre;

    }

    @Override
    public double hauteur (){
        return this.hauteur;

    }

    @Override
    public double largeur (){
        return this.largeur;
    }

    @Override
    public void deplacer(double dx, double dy) {
        this.centre = this.centre.plus(dx, dy);
    }

    @Override
    public IForme dupliquer() {
        return new Rectangle(new Point(centre.x(), centre.y()), largeur, hauteur);
    }

    @Override
    public void redimensionner(double newL, double newH){
        this.largeur=newL;
        this.hauteur=newH;
    }

    @Override
    public String description() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'description'");
    }
}
