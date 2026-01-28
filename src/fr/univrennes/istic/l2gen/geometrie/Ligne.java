package fr.univrennes.istic.l2gen.geometrie;
import java.util.List;
import java.util.ArrayList;

public class Ligne implements IForme {
    private List<Point> ligne;

    public Ligne (double... d){
        this.ligne = new ArrayList<>();
        for (int i = 0 ; i < d.length; i+=2){
            Point p = new Point(d[i], d[i++]);
            ligne.add(p);
        }
    }

    public void ajouterSommet (Point p){
        ligne.add(p);
    }

    public void ajouterSommet (double x , double y){
        ligne.add(new Point(x, y));
    }

    public Point centre (){
        double cumulX = 0;
        double cumulY = 0;
        for (int i = 0 ; i < ligne.size() ; i++){
            cumulX += ligne.get(i).x();
            cumulY += ligne.get(i).y();
        }
        return new Point(cumulX/ligne.size(), cumulY/ligne.size());
    }

    public String description (int i){
        String descriLigne = "";
        for (int h = 0 ; h < i ; h++){
            descriLigne += " ";
        }
        descriLigne += "Ligne ";
        for (int j = 0 ; j < ligne.size() ; j++){
            descriLigne += ligne.get(j).toString() + " ";
        }
        return descriLigne;
    }

    public List<Point> getSommets (){
        return ligne;
    }

    public double hauteur(){
        double yHaut = 0;
        double yBas = 0;
        for (int i=0 ; i<ligne.size(); i++){
            if (i==0) {
                yBas= ligne.get(i).y();
                yHaut= ligne.get(i).y();
            }
            else if (ligne.get(i).y() < yBas) {
                yBas = ligne.get(i).y();
            }
            else if (ligne.get(i).y() > yHaut){
                yHaut = ligne.get(i).y();
            }
        }
        return Math.abs(yHaut-yBas);
    }

    public double largeur (){
        double xDroite = 0;
        double xGauche = 0;
        for (int i=0 ; i<ligne.size(); i++){
            if (i==0) {
                xGauche= ligne.get(i).y();
                xDroite= ligne.get(i).y();
            }
            else if (ligne.get(i).y() < xGauche) {
                xGauche = ligne.get(i).y();
            }
            else if (ligne.get(i).y() > xDroite){
                xDroite = ligne.get(i).y();
            }
        }
        return Math.abs(xDroite-xGauche);
    }

    @Override
    public String description() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'description'");
    }
}