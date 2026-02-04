package fr.univrennes.istic.l2gen.geometrie;

public interface IForme {
    public Point centre();

    public String description(int n);

    public double hauteur();

    public double largeur();

    public String colorier();
}
