package fr.univrennes.istic.l2gen.geometrie;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class PolygoneTest {

    private Polygone p;

    @Before
    public void setup() {
        // Initialisation avant chaque test [cite: 167, 170]
        // Un Polygone en (10, 10) avec un côté de 50
        p = new Polygone(10, 10, 15, 15, 20,20);
    }

    @Test
    public void testAjouterSommet() {
        Point S = new Point(0, 0);
        p.ajouterSommet(S);
        assertTrue(p.getSommets().contains(S));

    }

    @Test
    public void testAjouterSommet2() {

    }

    @Test
    public void testCentre() {

    }

    @Test
    public void testColorier() {

    }

    @Test
    public void testDeplacer() {

    }

    @Test
    public void testDescription() {

    }

    @Test
    public void testDupliquer() {

    }

    @Test
    public void testEnSVG() {

    }

    @Test
    public void testGetSommets() {

    }

    @Test
    public void testHauteur() {

    }

    @Test
    public void testLargeur() {

    }

    @Test
    public void testRedimensionner() {

    }
}
