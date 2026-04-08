package test.fr.univrennes.istic.l2gen.visustats;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import fr.univrennes.istic.l2gen.visustats.DiagCamemberts;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;
import fr.univrennes.istic.l2gen.geometrie.*;
import java.util.List;
import java.lang.reflect.Field;

public class DiagCamembertsTest {

    private DiagCamemberts diag;

    @Before
    public void setUp() {
        diag = new DiagCamemberts("Test Camembert");
    }

    /**
     * Utilitaire pour accéder à la liste privée 'formes' de DiagCamemberts
     */
    @SuppressWarnings("unchecked")
    private List<IForme> getFormesInternes() throws Exception {
        Field field = DiagCamemberts.class.getDeclaredField("formes");
        field.setAccessible(true);
        return (List<IForme>) field.get(diag);
    }

    @Test
    public void testAjouterDonnees() {
        IDataVisualiseur retour = diag.ajouterDonnees("Série 1", 50.0, 50.0);
        // Vérification de l'API fluente
        assertNotNull(retour);
        assertEquals(diag, retour);
    }

    @Test
    public void testAgencer() throws Exception {
        // 10 + 10 = 20. Chaque part doit représenter 180 degrés (50%)
        diag.ajouterDonnees("Parts", 10.0, 10.0);
        diag.agencer();

        List<IForme> formes = getFormesInternes();
        assertEquals("On devrait avoir 2 secteurs pour 2 valeurs", 2, formes.size());
        assertTrue("Les formes doivent être des instances de Secteur", formes.get(0) instanceof Secteur);
    }

    @Test
    public void testEnSVG() {
        diag.ajouterDonnees("Parts", 100.0);
        diag.agencer();
        String svg = diag.enSVG();
        // Vérifie que le rendu contient au moins un élément de chemin SVG (souvent
        // utilisé pour les arcs)
        assertNotNull(svg);
        assertTrue("Le SVG doit contenir des données de dessin", svg.contains("<path") || svg.contains("arc"));
    }

    @Test
    public void testColorier() {
        diag.ajouterDonnees("P1", 10.0, 10.0);
        diag.agencer();
        diag.colorier("red", "blue");
        String svg = diag.enSVG();
        assertTrue("Le SVG doit contenir la couleur red", svg.contains("red"));
        assertTrue("Le SVG doit contenir la couleur blue", svg.contains("blue"));
    }

    @Test
    public void testDeplacer() {
        diag.ajouterDonnees("P1", 100.0);
        diag.agencer();
        IForme retour = diag.deplacer(10, 20);
        assertEquals(diag, retour);
    }

    @Test
    public void testLargeur() {
        diag.ajouterDonnees("P1", 100.0);
        diag.agencer();
        // Le rayon est de 100 dans ton code, la largeur doit être positive
        assertTrue(diag.largeur() > 0);
    }

    @Test
    public void testHauteur() {
        diag.ajouterDonnees("P1", 100.0);
        diag.agencer();
        assertTrue(diag.hauteur() > 0);
    }

    @Test
    public void testCentre() {
        diag.ajouterDonnees("P1", 100.0);
        diag.agencer();
        Point c = diag.centre();
        assertNotNull(c);
        // Le centre est calculé par largeur/2 et hauteur/2
        assertEquals(diag.largeur() / 2, c.x(), 0.1);
    }

    @Test
    public void testLegender() {
        IDataVisualiseur retour = diag.legender("A", "B");
        assertEquals(diag, retour);
    }

    @Test
    public void testDescription() {
        String desc = diag.description(0);
        assertNotNull(desc);
        // On vérifie que la description n'est pas vide
        assertFalse(desc.trim().isEmpty());
    }

    @Test
    public void testDupliquer() {
        IForme copie = diag.dupliquer();
        assertNotNull(copie);
        // La copie ne doit pas être la même instance mémoire
        assertNotSame(diag, copie);
    }

    @Test
    public void testRedimensionner() {
        diag.ajouterDonnees("P1", 100.0);
        diag.agencer();
        IForme retour = diag.redimensionner(2.0, 2.0);
        assertEquals(diag, retour);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRedimensionnerInvalide() {
        diag.redimensionner(-1, 1);
    }

    @Test
    public void testTourner() {
        diag.ajouterDonnees("P1", 100.0);
        diag.agencer();
        IForme retour = diag.tourner(90);
        assertEquals(diag, retour);
    }

    @Test
    public void testSetOptions() {
        IDataVisualiseur retour = diag.setOptions("option");
        assertEquals(diag, retour);
    }
}