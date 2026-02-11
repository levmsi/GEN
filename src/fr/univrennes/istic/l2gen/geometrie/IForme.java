package fr.univrennes.istic.l2gen.geometrie;

public interface IForme {
    public Point centre();

    public IForme colorier(String ... couleurs);

    public IForme deplacer(double dx, double dy);

    public String description(int n);

    public IForme dupliquer() throws Exception;

    public String enSVG();

    public double hauteur();

    public double largeur();

    public IForme redimensionner(double px, double py);
    
}
