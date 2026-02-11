package fr.univrennes.istic.l2gen.geometrie;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.List;

public class LigneTest {

    private Ligne ligne;

    /**
     * Initialisation commune avant chaque test.
     * Crée une ligne simple de (0,0) à (10,10).
     */
    @Before
    public void setUp() {
        ligne = new Ligne(0, 0, 10, 10);
    }

    @Test
    public void testConstructeurEtGetSommets() {
        // Pour ce test spécifique, on crée une nouvelle instance avec 3 points
        Ligne l = new Ligne(0, 0, 10, 10, 20, 0);
        List<Point> sommets = l.getSommets();

        assertEquals(3, sommets.size());
        assertEquals(0, sommets.get(0).x(), 0.001);
        assertEquals(10, sommets.get(1).y(), 0.001);
    }

    @Test
    public void testAjouterSommet() {
        // On part d'une ligne vide pour ce test
        Ligne l = new Ligne();
        l.ajouterSommet(new Point(5, 5));
        l.ajouterSommet(10, 15);

        assertEquals(2, l.getSommets().size());
        assertEquals(5, l.getSommets().get(0).x(), 0.001);
        assertEquals(15, l.getSommets().get(1).y(), 0.001);
    }

    @Test
    public void testCentre() {
        // Utilise l'instance créée dans @Before : (0,0) -> (10,10)
        // Centre attendu : (5, 5)
        Point centre = ligne.centre();

        assertEquals(5.0, centre.x(), 0.001);
        assertEquals(5.0, centre.y(), 0.001);
    }

    @Test
    public void testHauteurLargeur() {
        // Instance spécifique pour tester des bornes négatives et variées
        Ligne l = new Ligne(0, 0, 10, 20, -5, 5);

        // X: min -5, max 10 -> Largeur 15
        // Y: min 0, max 20 -> Hauteur 20
        assertEquals(20.0, l.hauteur(), 0.001);
        assertEquals(15.0, l.largeur(), 0.001);
    }

    @Test
    public void testDeplacer() {
        // Utilise l'instance du @Before
        ligne.deplacer(5, -2);

        List<Point> s = ligne.getSommets();
        // (0,0) -> (5, -2)
        assertEquals(5.0, s.get(0).x(), 0.001);
        assertEquals(-2.0, s.get(0).y(), 0.001);
        // (10,10) -> (15, 8)
        assertEquals(15.0, s.get(1).x(), 0.001);
        assertEquals(8.0, s.get(1).y(), 0.001);
    }

    @Test
    public void testDupliquer() {
        Ligne copie = (Ligne) ligne.dupliquer();

        // Vérifie l'égalité du contenu
        assertEquals(ligne.getSommets().size(), copie.getSommets().size());
        assertEquals(ligne.centre().x(), copie.centre().x(), 0.001);

        // Vérifie l'indépendance (copie profonde)
        copie.deplacer(100, 100);
        assertNotEquals(ligne.centre().x(), copie.centre().x(), 0.001);
        assertEquals(0.0, ligne.getSommets().get(0).x(), 0.001);
    }

    @Test
    public void testRedimensionner() {
        // Instance spécifique carrée pour faciliter le calcul mental
        Ligne carre = new Ligne(-5, -5, 5, -5, 5, 5, -5, 5);

        carre.redimensionner(2.0, 2.0);

        // Le centre (0,0) ne doit pas bouger
        assertEquals(0.0, carre.centre().x(), 0.001);

        // La largeur doit doubler (10 -> 20)
        assertEquals(20.0, carre.largeur(), 0.001);
    }

    @Test
    public void testEnSVG() {
        String svg = ligne.enSVG();

        assertNotNull(svg);
        assertTrue(svg.contains("<polyline"));
        // Vérifie au moins une coordonnée
        assertTrue(svg.contains("10.0"));
    }

    @Test
    public void testDescription() {
        // Teste la description de la ligne (0,0) -> (10,10)
        String desc = ligne.description(1);

        // Debug pour voir ce qui sort si le test échoue encore
        // System.out.println("DEBUG description: [" + desc + "]");

        assertTrue("La description doit commencer par l'indentation (2 espaces) + 'Ligne'",
                desc.startsWith("  Ligne"));
        assertTrue("La description doit contenir les coordonnées du premier point",
                desc.contains("0.0"));
        assertTrue("La description doit contenir les coordonnées du second point",
                desc.contains("10.0"));
    }
}