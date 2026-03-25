package fr.univrennes.istic.l2gen.visustats;

import java.util.ArrayList;

import fr.univrennes.istic.l2gen.geometrie.Alignement;
import fr.univrennes.istic.l2gen.geometrie.Groupe;
import fr.univrennes.istic.l2gen.geometrie.IForme;
import fr.univrennes.istic.l2gen.geometrie.Ligne;
import fr.univrennes.istic.l2gen.geometrie.Point;
import fr.univrennes.istic.l2gen.geometrie.Rectangle;
import fr.univrennes.istic.l2gen.geometrie.Texte;

public class Faisceau implements IForme{
    private String titre;
    private ArrayList<Double> data;
    private Groupe groupe;

    public Faisceau(String titre, double... samples){
        this.titre = titre;
        this.data = new ArrayList<>();
        for (double sample : samples) {
            this.data.add(sample);
        }
    }

    /* *
    * @param axeX Axe sur lequel aligner la gauche du faisceau
    * @param axeY Axe sur lequel aligner le bas du faisceau
    * @param largeur largeur totale du faisceau
    * @param echelle facteur d’echelle vertical pour les differentes barres
    * @param verticalement selon que les barres sont empilees
    * verticalement ou horizontalement
    */
    public void agencer (double axeX, double axeY, double largeur, double echelle, boolean verticalement ){
        Groupe g = new Groupe();
        double decalage;

        if (verticalement) {
            decalage = axeY;
        } else decalage = axeX + largeur/data.size()/2;

        for (double sample : data) {
            Rectangle r;
            if (verticalement) {
                decalage = decalage - echelle*sample/2;
                r = new Rectangle(axeX + largeur/2, decalage, largeur/data.size(), echelle*sample);
            }
            else {
                r = new Rectangle(decalage, axeY - echelle*sample/2, largeur/data.size(), echelle*sample);
                decalage += largeur/data.size();
            }
            g.ajouter(r);
        }
        Alignement bas = Alignement.BAS;
        Ligne l = new Ligne(axeX, axeY, axeX + largeur, axeY);

        Texte t = new Texte(axeX + largeur/2, axeY + 20, 12, titre);
        t.deplacer(-t.largeur()/2, 0);
        this.groupe = new Groupe(l, t, g);
    }

    @Override
    public Point centre() {
        return this.groupe.centre();
    }

    @Override
    public IForme colorier(String... couleurs) {
        this.groupe.colorier(couleurs);
        return this;
    }

    @Override
    public IForme deplacer(double dx, double dy) {
        this.groupe.deplacer(dx, dy);
        return this;
    }

    @Override
    public String description(int n) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'description'");
    }

    @Override
    public IForme dupliquer() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dupliquer'");
    }

    @Override
    public String enSVG() {
        return this.groupe.enSVG();
    }

    @Override
    public double hauteur() {
        return this.groupe.hauteur();
    }

    @Override
    public double largeur() {
        return this.groupe.largeur();
    }

    @Override
    public IForme redimensionner(double px, double py) {
        this.groupe.redimensionner(px, py);
        return this;
    }

    @Override
    public IForme tourner(int angle) {
        this.groupe.tourner(angle);
        return this;
    }
}
