import fr.univrennes.istic.l2gen.geometrie.IForme;
import fr.univrennes.istic.l2gen.geometrie.Triangle;

public class App {
    public static void main(String[] args) throws Exception {
        // 1. Créer un triangle (il sera blanc par défaut)
        IForme t = new Triangle(0, 0, 10, 0, 0, 10);
        
        // 2. Le colorier en rouge
        IForme tRouge = t.colorier("red");
        System.out.println(tRouge.enSVG());
    }
}
