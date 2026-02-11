package fr.univrennes.istic.l2gen.geometrie;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

public class RectangleTest {

<<<<<<< HEAD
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
=======
    private Rectangle rect;

    @Before
    public void setUp() {
        rect = new Rectangle(100.0, 200.0, 50.0, 25.0);
    }

    @Test
    public void testCentre() {
        assertEquals(100.0, rect.centre().x(), 0.001);
        assertEquals(200.0, rect.centre().y(), 0.001);
>>>>>>> 26aaf1dfca7ade13cf1eee0a2fbf38cc79596e4f
    }

    @Test
    public void testDeplacer() {
<<<<<<< HEAD
        r.deplacer(10, -10);
        assertEquals("Nouveau centre X incorrect", 110.0, r.centre().x(), 0.001);
        assertEquals("Nouveau centre Y incorrect", 90.0, r.centre().y(), 0.001);
=======
        rect.deplacer(10.0, -10.0);
        assertEquals(110.0, rect.centre().x(), 0.001);
        assertEquals(190.0, rect.centre().y(), 0.001);
>>>>>>> 26aaf1dfca7ade13cf1eee0a2fbf38cc79596e4f
    }

    @Test
    public void testDescription() {
<<<<<<< HEAD
        String desc = r.description(0);
        assertTrue(desc.contains("Rectangle"));
        assertTrue(desc.contains("Centre=100.0,100.0"));
        assertTrue(desc.contains("L=50.0"));
        assertTrue(desc.contains("H=20.0"));
=======
        String res=rect.description(1);
        assertEquals("  Rectangle Centre=100.0,200.0 L=50.0 H=25.0 Couleur=white", res);

>>>>>>> 26aaf1dfca7ade13cf1eee0a2fbf38cc79596e4f
    }

    @Test
    public void testDupliquer() {
<<<<<<< HEAD
        IForme copie = r.dupliquer();
        assertNotSame("La copie doit être une nouvelle instance", r, copie);
        assertEquals("La copie doit avoir le même centre X", r.centre().x(), copie.centre().x(), 0.001);
        assertEquals("La copie doit avoir la même largeur", r.largeur(), copie.largeur(), 0.001);
=======
        IForme copie = rect.dupliquer();
        assertEquals(rect.centre().x(), copie.centre().x(), 0.001);
        assertEquals(rect.largeur(), copie.largeur(), 0.001);
        assertEquals(rect.hauteur(), copie.hauteur(), 0.001);
>>>>>>> 26aaf1dfca7ade13cf1eee0a2fbf38cc79596e4f
    }

    @Test
    public void testEnSVG() {
<<<<<<< HEAD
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
=======
 
        String svg = rect.enSVG();
 
        assertTrue("Doit contenir la balise <rect>", svg.contains("<rect"));
        assertTrue("Doit contenir l'attribut x", svg.contains("x=\"75"));
        assertTrue("Doit contenir l'attribut y", svg.contains("y=\"187"));
        assertTrue("Doit contenir width", svg.contains("width=\"50"));
        assertTrue("Doit contenir height", svg.contains("height=\"25"));
        assertTrue("Doit contenir fill", svg.contains("fill=\"white\""));
        assertTrue("Doit contenir stroke", svg.contains("stroke=\"black\""));
>>>>>>> 26aaf1dfca7ade13cf1eee0a2fbf38cc79596e4f
    }

    @Test
    public void testHauteur() {
<<<<<<< HEAD
        assertEquals(20.0, r.hauteur(), 0.001);
=======
        assertEquals(25.0, rect.hauteur(), 0.01);
>>>>>>> 26aaf1dfca7ade13cf1eee0a2fbf38cc79596e4f
    }

    @Test
    public void testLargeur() {
<<<<<<< HEAD
        assertEquals(50.0, r.largeur(), 0.001);
    }

    @Test
    public void testRedimensionner() {
        r.redimensionner(2.0, 0.5);
        assertEquals("Largeur après redim incorrecte", 100.0, r.largeur(), 0.001); // 50 * 2
        assertEquals("Hauteur après redim incorrecte", 10.0, r.hauteur(), 0.001);  // 20 * 0.5
=======
        assertEquals(50.0, rect.largeur(), 0.01);

    }

    @Test
    public void testColorier() {
        IForme resultat = rect.colorier("red", "blue");
        assertNotSame(null, resultat);
    
        String svg = rect.enSVG();
        assertTrue(svg.contains("fill=\"red\""));
        assertTrue(svg.contains("stroke=\"blue\""));
    }

    @Test
    public void testRedimensionner() {
        rect.redimensionner(80.0, 40.0);
        assertEquals(4000.0, rect.largeur(), 0.001);
        assertEquals(1000.0, rect.hauteur(), 0.001);
>>>>>>> 26aaf1dfca7ade13cf1eee0a2fbf38cc79596e4f
    }
}

