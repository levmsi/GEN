package fr.univrennes.istic.l2gen.geometrie;

public class Rectangle implements IForme {

    private Point centre;
    private double largeur;
    private double hauteur;
    private String couleur = "white";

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
               + " L=" + largeur + " H=" + hauteur + " Couleur=" + couleur;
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
    public IForme colorier(String... couleurs) {
        if (couleurs.length > 0) {
            this.couleur = couleurs[0];
        }
        return this;
    }

    @Override
    public IForme deplacer(double dx, double dy) {
        this.centre = this.centre.plus(dx, dy);
        return this;
    }

    @Override
    public IForme dupliquer() {
        Rectangle copie = new Rectangle(this.centre, this.largeur, this.hauteur);
        copie.colorier(this.couleur); 
        return copie;
    }

    @Override
    public String enSVG() {
        double x = centre.x() - (largeur / 2);
        double y = centre.y() - (hauteur / 2);
        
        return "<rect x=\"" + x + "\" y=\"" + y + 
               "\" width=\"" + largeur + "\" height=\"" + hauteur + 
               "\" fill=\"" + couleur + "\" stroke=\"black\"/>";
    }

    @Override
    public IForme redimensionner(double px, double py) {
        this.largeur = this.largeur * px;
        this.hauteur = this.hauteur * py;
        return this;
    }


}
