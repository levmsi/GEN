package fr.univrennes.istic.l2gen.geometrie;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class SecteurTest {

    private Secteur secteur;

    // @Before indique que cette méthode est exécutée AVANT chaque test [cite:
    // 54-55]
    // Cela permet d'avoir un objet "frais" et réinitialisé à chaque fois
    @Before
    public void setUp() {
        // Secteur de test tiré de la Question 2 du TP [cite: 108-109]
        secteur = new Secteur(256, 256, 128, 0, 60);
    }

    @Test
    public void testCentre() {
        // On vérifie que le centre est bien (256.0, 256.0)
        assertEquals("Le X du centre doit être 256", 256.0, secteur.centre().x(), 0.001);
        assertEquals("Le Y du centre doit être 256", 256.0, secteur.centre().y(), 0.001);
    }

    @Test
    public void testDescription() {
        // Test de la Question 2 [cite: 107-111]
        String desc = secteur.description(1);

        // On vérifie que la description contient les bonnes informations
        assertEquals("  Secteur centre=256,256 r=128,0 Angle=0,0 Arc=60,0", desc);
    }

    @Test
    public void testDeplacer() {
        IForme deplace = secteur.deplacer(10, -10);

        // L'original ne doit pas avoir bougé (Immutabilité)
        assertEquals(256.0, secteur.centre().x(), 0.001);

        // Le nouveau doit être à la bonne place
        assertEquals(266.0, deplace.centre().x(), 0.001);
        assertEquals(246.0, deplace.centre().y(), 0.001);
    }

    @Test
    public void testDupliquer() {
        IForme copie = secteur.dupliquer();

        // assertNotSame vérifie que ce sont bien deux objets différents en mémoire
        assertNotSame(secteur, copie);
        assertEquals(secteur, copie);
    }

    @Test
    public void testRedimensionner() {
        // Test de la Question 3 [cite: 112-117]
        Secteur reduit = (Secteur) secteur.redimensionner(0.5, 0.5);

        // Le centre doit avoir été multiplié par 0.5
        assertEquals(128.0, reduit.centre().x(), 0.001);
        assertEquals(128.0, reduit.centre().y(), 0.001);

        // Le rayon doit aussi être divisé par 2 (128 * 0.5 = 64)
        assertTrue("Le rayon réduit doit être de 64.0", reduit.description(0).contains("r=64.0"));

        // L'angle et l'arc ne doivent pas changer
        assertEquals(0.0, reduit.getAngle(), 0.001);
        assertEquals(60.0, reduit.getArc(), 0.001);
    }

    @Test
    public void testEnSVG() {
        // Test de la Question 4 [cite: 121-126]
        String svg = secteur.enSVG();

        // Un secteur en SVG se dessine avec la balise complexe <path>
        assertTrue("Le SVG doit utiliser la balise <path>", svg.contains("<path"));
        assertTrue("Le SVG doit contenir l'attribut fill", svg.contains("fill=\"white\""));
        assertTrue("Le SVG doit contenir l'attribut stroke", svg.contains("stroke=\"black\""));
    }

    @Test
    public void testAligner() {
        secteur.aligner(IForme.Alignement.GAUCHE, 100);
        assertEquals(100.0, secteur.centre().x(), 0.001);
        
        secteur.aligner(IForme.Alignement.HAUT, 50);
        assertEquals(50.0, secteur.centre().y(), 0.001);
    }
}
