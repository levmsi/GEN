package fr.univrennes.istic.l2gen.geometrie;

public class Carre implements IForme {
    private Point centre;
    private double cote;
    private String couleur = "white";
    public Carre (double x, double y, String cote){

    }
    
    public Carre(double x, double y, double cote) {
        this.centre = new Point(x, y);
        this.cote = cote;
    }

    @Override
    public Point centre() {
        return new Point(centre.x() + cote / 2, centre.y() + cote / 2);
    }

    @Override
    public IForme deplacer(double dx, double dy) {
        this.centre = centre.plus(dx, dy);
        return this;
    }

    @Override
    public IForme colorier(String... couleurs) {
        if (couleurs.length > 0) {
            this.couleur = couleurs[0];
        }
        return this;
    }

    @Override
    public IForme redimensionner(double px, double py) {
        // Pour un carré, on peut multiplier le côté par px (échelle uniforme)
        this.cote = this.cote * px;
        return this;
    }

    @Override
    public String enSVG() {
        // Un carré en SVG peut s'écrire avec <rect> ou <polygon>
        // Utilisons <rect> qui est plus simple pour un carré
        return String.format(
            "<rect x=\"%f\" y=\"%f\" width=\"%f\" height=\"%f\" fill=\"%s\" stroke=\"black\" />",
            centre.x(), centre.y(), cote, cote, couleur
        );
    }

    @Override
    public String description(int indentation) {
        String margin = "  ".repeat(indentation);
        return String.format("%sCarré (x=%f, y=%f) côté=%f", margin, centre.x(), centre.y(), cote);
    }

    @Override
    public IForme dupliquer() {
        return new Carre(centre.x(), centre.y(), cote).colorier(couleur);
    }

    @Override
    public double hauteur() { return cote; }

    @Override
    public double largeur() { return cote; }
}
