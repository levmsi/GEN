package fr.univrennes.istic.l2gen.geometrie;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class RectangleTest {

private Rectangle rect;

    @Before
    public void setUp() {
        rect = new Rectangle(100.0, 200.0, 50.0, 25.0);
    }

    @Test
    public void testCentre() {
        assertEquals(100.0, rect.centre().x(), 0.001);
        assertEquals(200.0, rect.centre().y(), 0.001);
    }

    @Test
    public void testDeplacer() {
        rect.deplacer(10.0, -10.0);
        assertEquals(110.0, rect.centre().x(), 0.001);
        assertEquals(190.0, rect.centre().y(), 0.001);
    }

    @Test
    public void testDescription() {
        String res = rect.description(1);
        assertEquals("  Rectangle Centre=100.0,200.0 L=50.0 H=25.0 Couleur=white angle=0", res);
    }

    @Test
    public void testDupliquer() {
        IForme copie = rect.dupliquer();
        assertEquals(rect.centre().x(), copie.centre().x(), 0.001);
        assertEquals(rect.largeur(), copie.largeur(), 0.001);
        assertEquals(rect.hauteur(), copie.hauteur(), 0.001);
    }

    @Test
    public void testEnSVG() {
        String svg = rect.enSVG();
        assertTrue("Doit contenir la balise <rect>", svg.contains("<rect"));
        assertTrue("Doit contenir l'attribut x", svg.contains("x=\"75"));
        assertTrue("Doit contenir l'attribut y", svg.contains("y=\"187"));
        assertTrue("Doit contenir width", svg.contains("width=\"50"));
        assertTrue("Doit contenir height", svg.contains("height=\"25"));
        assertTrue("Doit contenir fill", svg.contains("fill=\"white\""));
        assertTrue("Doit contenir stroke", svg.contains("stroke=\"black\""));
    }

    @Test
    public void testHauteur() {
        assertEquals(25.0, rect.hauteur(), 0.01);
    }

    @Test
    public void testLargeur() {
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
        rect.redimensionner(1.6, 1.6); 
        assertEquals(80.0, rect.largeur(), 0.001);
        assertEquals(40.0, rect.hauteur(), 0.001);
    }

    /*@Test
    public void testAligner() {
        rect.aligner(Alignement.GAUCHE, 0);
        assertEquals(0.0, rect.centre().x(), 0.001);
    }

    @Test
    public void testAlignerGauche() {
        // rect centré en (100, 200), largeur 50 → bord gauche à x=75
        rect.aligner(Alignement.GAUCHE, 50.0);
        // le bord gauche doit être à 50, donc centre.x = 50 + 25 = 75
        assertEquals(75.0, rect.centre().x(), 0.001);
        assertEquals(200.0, rect.centre().y(), 0.001);
    }

    @Test
    public void testAlignerDroite() {
        // bord droit à x=75, donc centre.x = 75 - 25 = 50
        rect.aligner(Alignement.DROITE, 75.0);
        assertEquals(50.0, rect.centre().x(), 0.001);
        assertEquals(200.0, rect.centre().y(), 0.001);
    }

    @Test
    public void testAlignerHaut() {
        // bord haut à y=187.5, donc centre.y = 187.5 + 12.5 = 200 → pas de mouvement
        // on teste avec cible=100 : centre.y = 100 + 12.5 = 112.5
        rect.aligner(Alignement.HAUT, 100.0);
        assertEquals(100.0, rect.centre().x(), 0.001);
        assertEquals(112.5, rect.centre().y(), 0.001);
    }

    @Test
    public void testAlignerBas() {
        // bord bas à y=212.5, on cible 300 : centre.y = 300 - 12.5 = 287.5
        rect.aligner(Alignement.BAS, 300.0);
        assertEquals(100.0, rect.centre().x(), 0.001);
        assertEquals(287.5, rect.centre().y(), 0.001);
    }*/
}
