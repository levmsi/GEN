package fr.univrennes.istic.l2gen.geometrie;

import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

public class TriangleTest {

    private Triangle t;

    @Before
    public void setup() {
        // Initialisation d'un triangle rectangle simple pour les calculs :
        // Sommets : (0,0), (10,0), (0,10)
        // Largeur attendue : 10, Hauteur attendue : 10
        t = new Triangle(0, 0, 10, 0, 0, 10);
    }

    @Test
    public void testCentre() {
        Point centre = t.centre();
        // Barycentre : (0+10+0)/3 = 3.33..., (0+0+10)/3 = 3.33...
        assertEquals("X du centre incorrect", 10.0 / 3.0, centre.x(), 0.001);
        assertEquals("Y du centre incorrect", 10.0 / 3.0, centre.y(), 0.001);
    }

    @Test
    public void testDimensions() {
        assertEquals("Largeur incorrecte", 10.0, t.largeur(), 0.001);
        assertEquals("Hauteur incorrecte", 10.0, t.hauteur(), 0.001);
    }

    @Test
    public void testDeplacer() {
        // Attention : Triangle est immuable, deplacer() renvoie un NOUVEL objet
        IForme tDeplace = t.deplacer(5, 5);

        // Vérification que l'original n'a pas bougé
        Point centreOriginal = t.centre();
        assertEquals(10.0 / 3.0, centreOriginal.x(), 0.001);

        // Vérification du nouveau triangle
        // Les points devraient être (5,5), (15,5), (5,15)
        // Nouveau centre : (5+15+5)/3 = 25/3 = 8.33... (soit 3.33 + 5)
        Point centreDeplace = tDeplace.centre();
        assertEquals("Le déplacement en X n'est pas correct", (10.0 / 3.0) + 5, centreDeplace.x(), 0.001);
        assertEquals("Le déplacement en Y n'est pas correct", (10.0 / 3.0) + 5, centreDeplace.y(), 0.001);
    }

    @Test
    public void testColorier() {
        // Triangle est immuable, colorier renvoie une nouvelle instance
        IForme tRouge = t.colorier("red");

        // Vérification du SVG du nouveau triangle
        assertTrue("Le SVG devrait contenir la couleur red", tRouge.enSVG().contains("fill=\"red\""));

        // Vérification que l'original est toujours blanc (valeur par défaut)
        assertTrue("L'original devrait rester blanc", t.enSVG().contains("fill=\"white\""));
    }

    @Test
    public void testRedimensionner() {
        // Facteur 2x
        IForme tGrand = t.redimensionner(2, 2);

        // Les points deviennent (0,0), (20,0), (0,20)
        assertEquals("La largeur après redimensionnement est incorrecte", 20.0, tGrand.largeur(), 0.001);
        assertEquals("La hauteur après redimensionnement est incorrecte", 20.0, tGrand.hauteur(), 0.001);
    }

    @Test
    public void testEnSVG() {
        String svg = t.enSVG();
        // Vérifie la présence de la balise polygon
        assertTrue("Le SVG doit commencer par <polygon", svg.contains("<polygon"));
        // Vérifie les points (l'ordre dépend de l'implémentation, mais les valeurs doivent y être)
        assertTrue("Les coordonnées SVG sont incorrectes", svg.contains("0.0 0.0"));
        assertTrue("Les coordonnées SVG sont incorrectes", svg.contains("10.0 0.0"));
        assertTrue("Les coordonnées SVG sont incorrectes", svg.contains("0.0 10.0"));
        // Vérifie les attributs par défaut
        assertTrue("Doit contenir fill", svg.contains("fill=\"white\""));
        assertTrue("Doit contenir stroke", svg.contains("stroke=\"black\""));
    }

    @Test
    public void testDupliquer() {
        IForme copie = t.dupliquer();

        // Doit être un objet différent
        assertNotSame("La copie ne doit pas être la même référence", t, copie);

        // Mais avec le même contenu SVG
        assertEquals("Le SVG de la copie doit être identique", t.enSVG(), copie.enSVG());
    }

    @Test
    public void testAligner() {
        IForme tAligned = t.aligner(IForme.Alignement.GAUCHE, 20);
        assertEquals(20.0, tAligned.centre().x(), 0.001);
        
        assertEquals(10.0 / 3.0, t.centre().x(), 0.001);
    }
    
    @Test 
    public void testTourner() {
        assertEquals("Triangle 0.0,0.0 10.0,0.0 0.0,10.0, angle=0", t.description());
        t.tourner(20);
        assertEquals("Triangle 0.0,0.0 10.0,0.0 0.0,10.0, angle=20", t.description());
    }
}