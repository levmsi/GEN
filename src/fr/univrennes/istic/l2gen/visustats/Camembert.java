package fr.univrennes.istic.l2gen.visustats;

import fr.univrennes.istic.l2gen.geometrie.IForme;
import fr.univrennes.istic.l2gen.geometrie.Point;
import fr.univrennes.istic.l2gen.geometrie.Secteur;
import java.util.ArrayList;
import java.util.List;

public class Camembert implements IForme {
    private Point centre;
    private double rayon;
    private List<Secteur> secteurs;
    private double currentAngle = 0.0;

    public Camembert(Point centre, double rayon) {
        this.centre = centre;
        this.rayon = rayon;
        this.secteurs = new ArrayList<>();
    }

    public Camembert(double x, double y, double rayon) {
        this(new Point(x, y), rayon);
    }

    public Camembert ajouterSecteur(String couleur, double proportion) {
        // 1. Convertir la proportion (0.15) en degrés
        double angleDegres = proportion * 360.0;
        
        Secteur s = new Secteur(centre.x(), centre.y(), rayon, currentAngle, angleDegres);
        
        // 2. Écraser l'ancienne variable par la nouvelle instance coloriée
        s = (Secteur) s.colorier(couleur); 
        
        secteurs.add(s);
        currentAngle += angleDegres;
        return this;
    }

    @Override
    public String description(int n) {
        String indent = "  ".repeat(n);
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%sCamembert Centre=%.1f,%.1f Rayon=%.1f", indent, centre.x(), centre.y(), rayon));
        for (Secteur s : secteurs) {
            sb.append("\n").append(s.description(n + 1));
        }
        return sb.toString();
    }

    @Override
    public IForme colorier(String... couleurs) {
        return this;
    }

    @Override
    public IForme deplacer(double dx, double dy) {
        // 1. On crée un nouveau Camembert au nouveau centre
        Camembert nouveau = new Camembert(this.centre.plus(dx, dy), this.rayon);
        nouveau.currentAngle = this.currentAngle;
        
        // 2. On déplace tous les secteurs et on les ajoute au nouveau
        for (Secteur s : this.secteurs) {
            nouveau.secteurs.add((Secteur) s.deplacer(dx, dy));
        }
        
        return nouveau;
    }

    @Override
    public IForme dupliquer() {
        Camembert copie = new Camembert(this.centre, this.rayon);
        for (Secteur s : this.secteurs) {
            copie.secteurs.add((Secteur) s.dupliquer());
        }
        copie.currentAngle = this.currentAngle;
        return copie;
    }

    @Override
    public String enSVG() {
        StringBuilder sb = new StringBuilder();
        sb.append("<g>\n");
        for (Secteur s : secteurs) {
            sb.append("  ").append(s.enSVG()).append("\n");
        }
        sb.append("</g>");
        return sb.toString();
    }

    @Override
    public double hauteur() {
        return rayon * 2;
    }

    @Override
    public double largeur() {
        return rayon * 2;
    }

    public double getRayon() {
        return rayon;
    }

    @Override
    public IForme redimensionner(double px, double py) {
        this.rayon *= px;
        for (int i = 0; i < secteurs.size(); i++) {
            secteurs.set(i, (Secteur) secteurs.get(i).redimensionner(px, py));
        }
        return this;
    }

    @Override
    public IForme tourner(int angle) {
        for (int i = 0; i < secteurs.size(); i++) {
            secteurs.set(i, (Secteur) secteurs.get(i).tourner(angle));
        }
        return this;
    }

    @Override
    public Point centre() {
        return this.centre;
    }

    // ==========================================
    // FONCTION MANQUANTE AJOUTÉE ICI
    // ==========================================
    public List<Secteur> getSecteurs() {
        return this.secteurs;
    }
}