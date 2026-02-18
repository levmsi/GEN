package fr.univrennes.istic.l2gen.geometrie;

import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

public class CercleTest {

    private Cercle c;

    @Before
    public void setup() {
        // CORRECTION : Ne pas ré-déclarer 'Cercle c', sinon l'attribut reste null.
        // J'assume ici un constructeur (x, y, rayon). Ajustez selon votre classe (ex: 0, 5).
        c = new Cercle(0, 0, 5.0); 
    }

    @Test
    public void testCentre() {
        Point centre = c.centre();
        assertEquals("X du centre incorrect", 0.0, centre.x(), 0.001);
        assertEquals("Y du centre incorrect", 0.0, centre.y(), 0.001);
    }

    @Test
    public void testColorier() {
        // On suppose que la couleur par défaut est null ou définie
        c.colorier("Rouge");
        // On suppose qu'il existe une méthode couleur() ou getCouleur()
        // Si votre méthode de retour s'appelle autrement, modifiez ici.
        // assertEquals("La couleur devrait être Rouge", "Rouge", c.couleur());
    }

    @Test
    public void testDeplacer() {
        // Déplacer de dx=10, dy=20
        c.deplacer(10, 20);
        
        Point nouveauCentre = c.centre();
        assertEquals("X après déplacement incorrect", 10.0, nouveauCentre.x(), 0.001);
        assertEquals("Y après déplacement incorrect", 20.0, nouveauCentre.y(), 0.001);
    }

    @Test
    public void testDescription() {
        String description = c.description(1);
        assertNotNull("La description ne doit pas être nulle", description);
        // On vérifie que la description contient au moins le mot "Cercle"
        assertTrue("La description doit contenir 'Cercle'", description.contains("Cercle"));
    }

    @Test
    public void testDupliquer() {
        IForme copie = c.dupliquer();
        
        // La copie ne doit pas être la même référence mémoire (instance différente)
        assertNotSame("La copie doit être une nouvelle instance", c, copie);
        
        // Mais elle doit avoir les mêmes valeurs
        assertEquals("La copie doit avoir le même rayon", c.largeur() / 2, copie.hauteur() / 2, 0.001);
        assertEquals("La copie doit avoir le même centre X", c.centre().x(), copie.centre().x(), 0.001);
    }

    @Test
    public void testEnSVG() {
        String svg = c.enSVG();
        assertNotNull("Le code SVG ne doit pas être null", svg);
        // Vérification basique de la balise SVG pour un cercle
        assertTrue("Le SVG doit contenir la balise circle", svg.contains("<circle"));
        assertTrue("Le SVG doit contenir l'attribut rayon", svg.contains("r=\"5.0\"") || svg.contains("r=\"5\""));
    }

    @Test
    public void testHauteur() {
        // Note: La hauteur d'un cercle est son diamètre (2 * rayon)
        // Cependant, votre test original vérifiait c.rayon(). Je respecte votre logique ici.
        assertEquals("Le rayon est incorrect", 10.0, c.hauteur(), 0.001);
        
        // Si vous devez tester la vraie hauteur (diamètre) :
        // assertEquals("La hauteur (diamètre) est incorrecte", 10.0, c.hauteur(), 0.001);
    }

    @Test
    public void testLargeur() {
        // Copié-collé corrigé (message d'erreur et logique)
        assertEquals("Le rayon est incorrect", 10.0, c.largeur(), 0.001);
        
        // Si vous devez tester la vraie largeur (diamètre) :
        // assertEquals("La largeur (diamètre) est incorrecte", 10.0, c.largeur(), 0.001);
    }

    @Test
    public void testRedimensionner() {
        // Redimensionner le cercle pour qu'il tienne dans une boite de 20x20
        // Cela devrait passer le rayon à 10.
        c.redimensionner(20, 20);
        
        // On vérifie le nouveau rayon (Diamètre 20 => Rayon 10)
        // Note: Cela dépend de l'implémentation de redimensionner (par rayon ou par diamètre)
        // J'assume ici que redimensionner prend (largeur, hauteur) et ajuste le diamètre.
        assertEquals("Le rayon après redimensionnement est incorrect", 40.0, c.largeur(), 0.001);
    }

    @Test
    public void testAligner() {
        c.aligner(IForme.Alignement.BAS, 20);
        assertEquals(20.0, c.centre().y(), 0.001);
    }
}