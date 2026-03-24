package fr.univrennes.istic.l2gen.geometrie;

import java.util.ArrayList;
import java.util.List;

/**
 * La classe Groupe permet de manipuler un ensemble de formes comme une seule
 * entité.
 */
public class Groupe implements IForme {

    private List<IForme> formes;

    /**
     * Constructeur prenant un nombre variable de formes (ou un tableau).
     * 
     * @param formes Les formes à ajouter au groupe.
     */
    public Groupe(IForme... formes) {
        this.formes = new ArrayList<>();
        for (IForme f : formes) {
            this.formes.add(f);
        }
    }

    /**
     * Ajoute une forme au groupe.
     * 
     * @param f La forme à ajouter.
     */
    public void ajouter(IForme f) {
        this.formes.add(f);
    }

    /**
     * Calcule le centre du groupe.
     * Le centre est défini comme la moyenne des centres de toutes les formes
     * contenues.
     * 
     * @return Le point central du groupe.
     */
    @Override
    public Point centre() {
        if (formes.isEmpty()) {
            return new Point(0, 0);
        }
        double sumX = 0;
        double sumY = 0;
        for (IForme f : formes) {
            Point p = f.centre();
            sumX += p.x();
            sumY += p.y();
        }
        return new Point(sumX / formes.size(), sumY / formes.size());
    }

    /**
     * Fournit une description textuelle de la hiérarchie du groupe.
     * 
     * @param n Le niveau d'indentation.
     * @return La description indentée du groupe et de ses enfants.
     */
    @Override
    public String description(int n) {
        String indentation = "";
        for (int i = 0; i < n; i++) {
            indentation += "  ";
        }

        StringBuilder sb = new StringBuilder();
        sb.append(indentation).append("Groupe\n");
        for (IForme f : formes) {
            sb.append(f.description(n + 1)).append("\n");
        }
        // On retire le dernier saut de ligne pour éviter une ligne vide en trop à la
        // fin
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '\n') {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    /**
     * Calcule la hauteur totale du groupe (boîte englobante).
     * 
     * @return La hauteur maximale couvrant toutes les formes.
     */
    @Override
    public double hauteur() {
        if (formes.isEmpty())
            return 0;

        double minY = Double.MAX_VALUE;
        double maxY = -Double.MAX_VALUE;

        for (IForme f : formes) {
            Point c = f.centre();
            double h = f.hauteur();
            // Estimation des bornes de la forme (suppose que le centre est au milieu)
            double top = c.y() - h / 2;
            double bottom = c.y() + h / 2; // Selon l'orientation de l'axe Y, min/max peuvent s'inverser, on prend les
                                           // deux

            if (top < minY)
                minY = top;
            if (top > maxY)
                maxY = top;
            if (bottom < minY)
                minY = bottom;
            if (bottom > maxY)
                maxY = bottom;
        }
        return Math.abs(maxY - minY);
    }

    /**
     * Calcule la largeur totale du groupe (boîte englobante).
     * 
     * @return La largeur maximale couvrant toutes les formes.
     */
    @Override
    public double largeur() {
        if (formes.isEmpty())
            return 0;

        double minX = Double.MAX_VALUE;
        double maxX = -Double.MAX_VALUE;

        for (IForme f : formes) {
            Point c = f.centre();
            double w = f.largeur();
            // Estimation des bornes
            double left = c.x() - w / 2;
            double right = c.x() + w / 2;

            if (left < minX)
                minX = left;
            if (left > maxX)
                maxX = left;
            if (right < minX)
                minX = right;
            if (right > maxX)
                maxX = right;
        }
        return Math.abs(maxX - minX);
    }

    /**
     * Colorie toutes les formes du groupe.
     * 
     * @param couleurs Les couleurs à appliquer.
     * @return L'instance courante du groupe.
     */
    @Override
    public IForme colorier(String... couleurs) {
        if (couleurs.length == 0)
            return this;

        int colorIndex = 0;
        for (IForme f : formes) {
            // Applique la couleur courante à l'enfant
            f.colorier(couleurs[colorIndex]);

            // Passe à la couleur suivante
            if (colorIndex == couleurs.length) {
                break;
            }
            colorIndex++;
        }
        return this;
    }

    /**
     * Déplace toutes les formes du groupe.
     * 
     * @param dx Déplacement en X.
     * @param dy Déplacement en Y.
     * @return L'instance courante du groupe.
     */
    @Override
    public IForme deplacer(double dx, double dy) {
        for (IForme f : formes) {
            f.deplacer(dx, dy);
        }
        return this;
    }

    /**
     * Crée une copie profonde du groupe et de ses enfants.
     * 
     * @return Une nouvelle instance de Groupe indépendante.
     */
    @Override
    public IForme dupliquer() {
        Groupe copie = new Groupe();
        for (IForme f : formes) {
            copie.ajouter(f.dupliquer());
        }
        return copie;
    }

    /**
     * Génère le code SVG pour le groupe.
     * Les formes sont regroupées dans une balise <g>.
     * 
     * @return La chaîne SVG.
     */
    @Override
    public String enSVG() {
        StringBuilder sb = new StringBuilder();
        sb.append("<g>\n");
        
        for (IForme f : this.formes) {
            sb.append("  ").append(f.enSVG()).append("\n");
        }
        
        sb.append("</g>");
        
        return sb.toString();
    }

    /**
     * Redimensionne toutes les formes du groupe.
     * 
     * @param px Facteur d'échelle en X.
     * @param py Facteur d'échelle en Y.
     * @return L'instance courante du groupe.
     */
    @Override
    public IForme redimensionner(double px, double py) {
        for (IForme f : formes) {
            f.redimensionner(px, py);
        }
        return this;
    }

        /**
        * Tourne toutes les formes du groupe d'un angle donné.
        * 
        * @param angle L'angle de rotation en degrés.
        * @return L'instance courante du groupe.
        */
    @Override
    public IForme tourner(int angle) {
        for (IForme f : formes) {
            f.tourner(angle);
        }
        return this;
    }

    public List<IForme> getFormes() {
        return formes;
    }

    /* *
    * Vide ce groupe de tous ses elements
    * @return IForme : ce groupe qui ne contient plus aucun element
    */
    public IForme vider() {
        for (IForme f : formes) {
            f = null;
        }
        return this;
    }

    /**
    * @param alignement direction HAUT , BAS , DROITE , GAUCHE tc .
    * @param cible ligne horizontale ou verticale sur laquelle
    * doivent s’aligner chacun des elements du groupe
    * @return IForme
    */
    public IForme aligner(Alignement alignement, double cible) {
        double dx = 0;
        double dy = 0;
        switch (alignement) {
            case GAUCHE:
                // Cible - bord gauche (centre - largeur/2)
                dx = cible - (this.centre().x() - this.largeur() / 2.0);
                break;
            case DROITE:
                // Cible - bord droit (centre + largeur/2)
                dx = cible - (this.centre().x() + this.largeur() / 2.0);
                break;
            case HAUT:
                // Cible - bord haut (centre - hauteur/2)
                dy = cible - (this.centre().y() - this.hauteur() / 2.0);
                break;
            case BAS:
                // Cible - bord bas (centre + hauteur/2)
                dy = cible - (this.centre().y() + this.hauteur() / 2.0);
                System.out.println(dy);
                break;
            default:
                throw new IllegalArgumentException("Alignement inconnu: " + alignement);
        }
        return this.deplacer(dx, dy);
    }

    /* *
    * @param alignement direction HAUT , BAS , DROITE , GAUCHE tc .
    * @param cible ligne horizontale ou verticale sur laquelle
    * doivent s ’ empiler chacun des elements du groupe
    * @param separation : distance entre chaque element empile
    * @return IForme
    */
    public IForme empilerElements (Alignement alignement , double cible , double separation ) {
        aligner(alignement, cible + separation);
        return this;
    }
}