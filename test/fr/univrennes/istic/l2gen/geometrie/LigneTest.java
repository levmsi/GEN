package fr.univrennes.istic.l2gen.geometrie;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;

public class LigneTest {

    @Test
    public void testConstructeurEtGetSommets() {
        // Test constructeur varargs
        Ligne ligne = new Ligne(0, 0, 10, 10, 20, 0);
        List<Point> sommets = ligne.getSommets();

        assertEquals(3, sommets.size());
        assertEquals(0, sommets.get(0).x(), 0.001);
        assertEquals(0, sommets.get(0).y(), 0.001);
        assertEquals(10, sommets.get(1).x(), 0.001);
        assertEquals(10, sommets.get(1).y(), 0.001);
    }

    @Test
    public void testAjouterSommet() {
        Ligne ligne = new Ligne();
        ligne.ajouterSommet(new Point(5, 5));
        ligne.ajouterSommet(10, 15);

        assertEquals(2, ligne.getSommets().size());
        assertEquals(5, ligne.getSommets().get(0).x(), 0.001);
        assertEquals(15, ligne.getSommets().get(1).y(), 0.001);
    }

    @Test
    public void testCentre() {
        // Ligne: (0,0) -> (10,10)
        // Centre attendu: (5, 5)
        Ligne ligne = new Ligne(0, 0, 10, 10);
        Point centre = ligne.centre();

        assertEquals(5.0, centre.x(), 0.001);
        assertEquals(5.0, centre.y(), 0.001);

        // Ligne triangle: (0,0), (10,0), (5, 15)
        // Moyenne X: (0+10+5)/3 = 5
        // Moyenne Y: (0+0+15)/3 = 5
        Ligne triangle = new Ligne(0, 0, 10, 0, 5, 15);
        Point cTri = triangle.centre();
        assertEquals(5.0, cTri.x(), 0.001);
        assertEquals(5.0, cTri.y(), 0.001);
    }

    @Test
    public void testHauteurLargeur() {
        // Points: (0,0), (10, 20), (-5, 5)
        // X: min -5, max 10 -> Largeur 15
        // Y: min 0, max 20 -> Hauteur 20
        Ligne ligne = new Ligne(0, 0, 10, 20, -5, 5);

        assertEquals(20.0, ligne.hauteur(), 0.001);
        assertEquals(15.0, ligne.largeur(), 0.001);
    }

    @Test
    public void testDeplacer() {
        Ligne ligne = new Ligne(0, 0, 10, 10);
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
        Ligne originale = new Ligne(0, 0, 10, 10);
        Ligne copie = (Ligne) originale.dupliquer();

        // Vérifie que les contenus sont identiques
        assertEquals(originale.getSommets().size(), copie.getSommets().size());
        assertEquals(originale.centre().x(), copie.centre().x(), 0.001);

        // Vérifie que c'est une copie profonde (modifier la copie n'affecte pas
        // l'original)
        copie.deplacer(100, 100);
        assertNotEquals(originale.centre().x(), copie.centre().x(), 0.001);
        assertEquals(0.0, originale.getSommets().get(0).x(), 0.001);
    }

    @Test
    public void testRedimensionner() {
        // Carré centré en (0,0) de côté 10 : (-5,-5), (5,-5), (5,5), (-5,5)
        // Centre = (0,0)
        Ligne carre = new Ligne(-5, -5, 5, -5, 5, 5, -5, 5);

        // On double la taille (facteur 2)
        carre.redimensionner(2.0, 2.0);

        // Le centre ne doit pas bouger
        assertEquals(0.0, carre.centre().x(), 0.001);
        assertEquals(0.0, carre.centre().y(), 0.001);

        // Les points doivent être à 10 du centre maintenant (largeur totale 20)
        List<Point> s = carre.getSommets();
        assertEquals(-10.0, s.get(0).x(), 0.001);
        assertEquals(-10.0, s.get(0).y(), 0.001);
        assertEquals(20.0, carre.largeur(), 0.001);
    }

    @Test
    public void testEnSVG() {
        Ligne ligne = new Ligne(0, 0, 10, 10);
        String svg = ligne.enSVG();

        // Vérifie la présence des balises et attributs essentiels
        assertTrue(svg.contains("<polyline"));
        assertTrue(svg.contains("points=\"0.0 0.0 10.0 10.0\"")); // ou avec des virgules selon locale, adapter si
                                                                  // besoin
        // Note: Si votre implémentation utilise des locales différentes pour les
        // nombres,
        // adaptez le test (ex: "0,0" vs "0.0"). Java utilise souvent . par défaut.
    }

    @Test
    public void testDescription() {
        Ligne ligne = new Ligne(0, 0, 10, 10);
        String desc = ligne.description(1);

        // Vérifie l'indentation (2 espaces pour niveau 1) et le contenu
        assertTrue(desc.startsWith("  Ligne"));
        assertTrue(desc.contains("0.0")); // Vérifie qu'on affiche les coordonnées
    }
}