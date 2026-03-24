package fr.univrennes.istic.l2gen.visustats;

import java.util.ArrayList;
import java.util.List;

import fr.univrennes.istic.l2gen.geometrie.Cercle;
import fr.univrennes.istic.l2gen.geometrie.Groupe;
import fr.univrennes.istic.l2gen.geometrie.IForme;
import fr.univrennes.istic.l2gen.geometrie.Point;
import fr.univrennes.istic.l2gen.geometrie.Secteur;
import java.util.ArrayList;
import java.util.List;

public class Camembert implements IForme {
    private Point centre;
    private double rayon;
    private Groupe groupe;
    private double lastAngle;
    private ArrayList<Secteur> secteurs;

    public Camembert(Point centre, double rayon) {
        this.centre = centre;
        this.rayon = rayon;
        secteurs = new ArrayList<>();
        Cercle c = new Cercle(centre, rayon);
        this.groupe = new Groupe(c);
        this.lastAngle = 0;
    }

    public Camembert(double x, double y, double rayon) {
        this(new Point(x, y), rayon);
    }

    public Camembert ajouterSecteur(String couleur, double proportion) {
        Secteur s = new Secteur(centre.x(), centre.y(), rayon, lastAngle, proportion * 360);
        s = (Secteur) s.colorier(couleur); 
        this.lastAngle += proportion*360;
        this.groupe.ajouter(s);
        this.secteurs.add(s);
        return this;
    }

    @Override
    public String description(int n) {
        String indent = "  ".repeat(n);
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%sCamembert Centre=%.1f,%.1f Rayon=%.1f", indent, centre.x(), centre.y(), rayon));
        for (Secteur secteur : secteurs) {
            sb.append("\n").append(secteur.description(n + 1));
        }
        return sb.toString();
    }

    @Override
    public IForme colorier(String... couleurs) {
        int cmp = 0;
        if (couleurs.length == 0) {
            return this;
        }
        for (Secteur secteur : secteurs) {
            secteur.colorier(couleurs[cmp]);
            if (cmp == couleurs.length) {
                break;
            }
            cmp++;
        }
        return this;
    }

    @Override
    public IForme deplacer(double dx, double dy) {
        groupe.deplacer(dx, dy);
        return this;
    }

    @Override
    public IForme dupliquer() {
        Camembert copie = new Camembert(this.centre, this.rayon);
        for (Secteur s : secteurs) {
            copie.ajouterSecteur(s.getCouleur(), s.getArc()/360);
        }
        copie.lastAngle = this.lastAngle;
        return copie;
    }

    @Override
    public String enSVG() {
        return groupe.enSVG();
    }

    @Override
    public double hauteur() {
        return rayon * 2;
    }

    @Override
    public double largeur() {
        return rayon * 2;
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

}
