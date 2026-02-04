import fr.univrennes.istic.l2gen.geometrie.IForme;
import fr.univrennes.istic.l2gen.geometrie.Triangle;
import fr.univrennes.istic.l2gen.geometrie.Carre;

public class App {
public static void main(String[] args) {

        IForme monCarre = new Carre(10, 20, 30);

        System.out.println(monCarre.enSVG());
    }
}
