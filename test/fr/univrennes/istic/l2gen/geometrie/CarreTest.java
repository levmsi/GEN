package fr.univrennes.istic.l2gen.geometrie;

import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

public class CarreTest {

    private Carre c;

    @Before
    public void setup() {
        // Initialisation avant chaque test [cite: 167, 170]
        // Un carré en (10, 10) avec un côté de 50
        c = new Carre(10, 10, 50);
    }

    @Test
    public void testCentre() {

        Point centre = c.centre();
        // Le centre d'un carré (10,10) de côté 50 est (35, 35)
        assertEquals("X du centre incorrect", 35.0, centre.x(), 0.001);
        assertEquals("Y du centre incorrect", 35.0, centre.y(), 0.001);

    }

    @Test
    public void testColorier() {

        // Test de l'API Fluent : la méthode doit retourner l'objet lui-même (this)
        IForme retour = c.colorier("red");
        assertSame("La méthode colorier doit retourner l'instance elle-même", c, retour);

        // Vérification que la couleur est bien appliquée dans le code SVG
        assertTrue("Le SVG devrait contenir la couleur rouge", c.enSVG().contains("red"));

    }

    @Test
    public void testDeplacer() {

        c.deplacer(10, 5); // Déplacement relatif
        Point centre = c.centre();
        // Nouveau centre : (35+10, 35+5) = (45, 40)
        assertEquals(45.0, centre.x(), 0.001);
        assertEquals(40.0, centre.y(), 0.001);

    }

    @Test
    public void testDescription() {
        String desc = c.description(0);
        System.out.println("DEBUG - Description reçue : [" + desc + "]"); // Affiche la chaîne réelle
        assertTrue("Le mot 'Carré' est absent", desc.contains("Carré"));
        assertTrue("La valeur '50' est absente", desc.contains("50"));
    }

    @Test
    public void testDupliquer() {
        IForme copie = c.dupliquer();

        // La copie doit être un nouvel objet différent en mémoire (pas la même
        // référence)
        assertNotSame("La copie ne doit pas être le même objet que l'original", c, copie);

        // Mais la copie doit avoir les mêmes propriétés géométriques
        assertEquals("Le centre X de la copie est incorrect", c.centre().x(), copie.centre().x(), 0.001);
        assertEquals("La largeur de la copie est incorrecte", c.largeur(), copie.largeur(), 0.001);
    }

    @Test
    public void testEnSVG() {

        String svg = c.enSVG();
        // Un carré doit générer une balise rect ou polygon [cite: 158]
        assertTrue("Le SVG doit contenir <rect ou <polygon",
                svg.contains("<rect") || svg.contains("<polygon"));

    }

    @Test
    public void testHauteur() {
        // Pour un carré, la hauteur doit être égale au côté défini dans le constructeur
        assertEquals("La hauteur du carré est incorrecte", 50.0, c.hauteur(), 0.001);

    }

    @Test
    public void testLargeur() {
        // De même, la largeur doit être égale au côté
        assertEquals("La largeur du carré est incorrecte", 50.0, c.largeur(), 0.001);
    }

    @Test
    public void testRedimensionner() {
        // On applique un facteur d'échelle de 2 (le côté doit passer de 50 à 100)
        c.redimensionner(2, 2);
        assertEquals("La largeur après redimensionnement est incorrecte", 100.0, c.largeur(), 0.001);
        assertEquals("La hauteur après redimensionnement est incorrecte", 100.0, c.hauteur(), 0.001);
    }

    @Test
    public void testTourner() {
        // 1. On tourne le carré de 45 degrés
        c.tourner(45);
        
        // 2. On vérifie l'Oracle via la méthode description()
        // Le sujet précise que "angle=xxx" doit apparaître
        String desc = c.description(0);
        assertTrue("La description devrait contenir 'angle=45'", desc.contains("angle=45"));
    }

    @Test
    public void testAlignerHAUT() {
        // Un carré de côté 50 placé n'importe où
        Carre c = new Carre(new Point(0, 0), 50);
        
        // On aligne le HAUT sur la ligne y = 100
        c.aligner(Alignement.HAUT, 100);
        
        // Oracle : le haut est à 100, donc le centre est à 100 + (50/2) = 125
        assertEquals(125.0, c.centre().y(), 0.1);
    }

    @Test
    public void testAlignerBAS() {
        Carre c = new Carre(new Point(0, 0), 50);
        
        // On aligne le BAS sur la ligne y = 200
        c.aligner(Alignement.BAS, 200);
        
        // Oracle : le bas est à 200, donc le centre est à 200 - (50/2) = 175
        assertEquals(175.0, c.centre().y(), 0.1);
    }

    @Test
    public void testAlignerGAUCHE() {
        Carre c = new Carre(new Point(0, 0), 50);
        
        c.aligner(Alignement.GAUCHE, 50);
        
        // Oracle : gauche à 50 -> centre x = 50 + 25 = 75
        assertEquals(75.0, c.centre().x(), 0.1);
    }

    @Test
    public void testAlignerDROITE() {
        Carre c = new Carre(new Point(0, 0), 50);
        
        c.aligner(Alignement.DROITE, 300);
        
        // Oracle : droite à 300 -> centre x = 300 - 25 = 275
        assertEquals(275.0, c.centre().x(), 0.1);
    }
}
