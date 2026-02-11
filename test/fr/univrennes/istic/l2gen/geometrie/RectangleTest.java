package fr.univrennes.istic.l2gen.geometrie;

import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

public class RectangleTest {

    private Rectangle r;

    @Before
    public void setup() {
        // Initialisation d'un rectangle centré en (100, 100) avec largeur 50 et hauteur 20
        r = new Rectangle(100, 100, 50, 20);
    }

    @Test
    public void testCentre() {
        Point c = r.centre();
        assertEquals("X du centre incorrect", 100.0, c.x(), 0.001);
        assertEquals("Y du centre incorrect", 100.0, c.y(), 0.001);
    }

    @Test
    public void testColorier() {
        // Test Fluent API
        IForme retour = r.colorier("blue");
        assertSame("La méthode doit retourner l'instance courante", r, retour);
        
        // Vérification SVG
        assertTrue("La couleur doit être mise à jour dans le SVG", r.enSVG().contains("fill=\"blue\""));
    }

    @Test
    public void testDeplacer() {
        r.deplacer(10, -10);
        assertEquals("Nouveau centre X incorrect", 110.0, r.centre().x(), 0.001);
        assertEquals("Nouveau centre Y incorrect", 90.0, r.centre().y(), 0.001);
    }

    @Test
    public void testDescription() {
        String desc = r.description(0);
        assertTrue(desc.contains("Rectangle"));
        assertTrue(desc.contains("Centre=100.0,100.0"));
        assertTrue(desc.contains("L=50.0"));
        assertTrue(desc.contains("H=20.0"));
    }

    @Test
    public void testDupliquer() {
        IForme copie = r.dupliquer();
        assertNotSame("La copie doit être une nouvelle instance", r, copie);
        assertEquals("La copie doit avoir le même centre X", r.centre().x(), copie.centre().x(), 0.001);
        assertEquals("La copie doit avoir la même largeur", r.largeur(), copie.largeur(), 0.001);
    }

    @Test
    public void testEnSVG() {
        // Le SVG d'un rectangle utilise le coin supérieur gauche (x, y)
        // Centre (100, 100), Largeur 50, Hauteur 20
        // x = 100 - (50/2) = 75
        // y = 100 - (20/2) = 90
        String svg = r.enSVG();
        assertTrue("Doit contenir la balise rect", svg.contains("<rect"));
        assertTrue("Attribut x incorrect", svg.contains("x=\"75.0\""));
        assertTrue("Attribut y incorrect", svg.contains("y=\"90.0\""));
        assertTrue("Largeur incorrecte", svg.contains("width=\"50.0\""));
        assertTrue("Hauteur incorrecte", svg.contains("height=\"20.0\""));
    }

    @Test
    public void testHauteur() {
        assertEquals(20.0, r.hauteur(), 0.001);
    }

    @Test
    public void testLargeur() {
        assertEquals(50.0, r.largeur(), 0.001);
    }

    @Test
    public void testRedimensionner() {
        r.redimensionner(2.0, 0.5);
        assertEquals("Largeur après redim incorrecte", 100.0, r.largeur(), 0.001); // 50 * 2
        assertEquals("Hauteur après redim incorrecte", 10.0, r.hauteur(), 0.001);  // 20 * 0.5
    }
}
