package test.fr.univrennes.istic.l2gen.visustats;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import fr.univrennes.istic.l2gen.visustats.DiagColonnes;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;
import fr.univrennes.istic.l2gen.geometrie.*;
import java.util.List;
import java.lang.reflect.Field;

public class DiagColonnesTest {

    private DiagColonnes diag;

    @Before
    public void setUp() {
        diag = new DiagColonnes("Test Colonnes");
    }

    @SuppressWarnings("unchecked")
    private List<IForme> getFormesInternes() throws Exception {
        Field field = DiagColonnes.class.getDeclaredField("formes");
        field.setAccessible(true);
        return (List<IForme>) field.get(diag);
    }

    // --- TESTS LOGIQUE MÉTIER (Visualisation) ---

    @Test
    public void testAjouterDonnees() {
        IDataVisualiseur retour = diag.ajouterDonnees("2026", 10.0, 20.0);
        assertEquals("L'API doit être fluente (retourner this)", diag, retour);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAjouterDonneesInvalides() {
        diag.ajouterDonnees("Erreur", new double[0]);
    }

    @Test
    public void testLegender() {
        IDataVisualiseur retour = diag.legender("Afrique", "Asie");
        assertEquals(diag, retour);
    }

    @Test
    public void testAgencer() throws Exception {
        diag.ajouterDonnees("2010", 100.0, 200.0);
        diag.legender("A", "B");
        diag.agencer();

        List<IForme> formes = getFormesInternes();
        assertFalse("La liste des formes ne doit pas être vide après agencement", formes.isEmpty());
        
        long nbRect = formes.stream().filter(f -> f instanceof Rectangle).count();
        // 2 colonnes + 2 carrés de légende = 4 rectangles
        assertTrue("On attend au moins 4 rectangles", nbRect >= 4);
    }

    @Test
    public void testSetOptions() {
        assertEquals(diag, diag.setOptions("option"));
    }

    // --- TESTS GÉOMÉTRIQUES (Implémentation IForme) ---

    @Test
    public void testEnSVG() {
        diag.ajouterDonnees("T1", 50.0);
        diag.agencer();
        String svg = diag.enSVG();
        assertTrue("Le SVG doit contenir le titre", svg.contains("Emissions de CO2"));
        assertTrue("Le SVG doit contenir des balises rect", svg.contains("<rect"));
    }

    @Test
    public void testColorier() {
        diag.ajouterDonnees("T1", 50.0);
        diag.agencer(); // Crée les formes
        diag.colorier("pink");
        assertTrue("Le SVG doit contenir la couleur pink", diag.enSVG().contains("fill=\"pink\""));
    }

    @Test
    public void testDeplacer() {
        diag.ajouterDonnees("T1", 50.0);
        diag.agencer();
        IForme retour = diag.deplacer(10, 10);
        assertEquals(diag, retour);
    }

    @Test
    public void testLargeur() {
        diag.ajouterDonnees("T1", 50.0);
        diag.agencer();
        assertTrue("La largeur doit être positive", diag.largeur() > 0);
    }

    @Test
    public void testHauteur() {
        diag.ajouterDonnees("T1", 50.0);
        diag.agencer();
        assertTrue("La hauteur doit être positive", diag.hauteur() > 0);
    }

    @Test
    public void testCentre() {
        diag.ajouterDonnees("T1", 50.0);
        diag.agencer();
        Point c = diag.centre();
        assertNotNull(c);
        assertEquals(diag.largeur() / 2, c.x(), 0.01);
    }

    @Test
    public void testDescription() {
        String desc = diag.description(0);
        assertTrue(desc.contains("Diagramme Colonnes"));
    }

    @Test
    public void testDupliquer() {
        IForme copie = diag.dupliquer();
        assertNotNull(copie);
        assertNotSame(diag, copie);
    }

    @Test
    public void testRedimensionner() {
        diag.ajouterDonnees("T1", 50.0);
        diag.agencer();
        IForme retour = diag.redimensionner(2, 2);
        assertEquals(diag, retour);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRedimensionnerInvalide() {
        diag.redimensionner(0, 1);
    }

    @Test
    public void testTourner() {
        diag.ajouterDonnees("T1", 50.0);
        diag.agencer();
        IForme retour = diag.tourner(90);
        assertEquals(diag, retour);
    }

    // --- TESTS COMPLÉMENTAIRES (Cas limites / Série 2) ---

    @Test
    public void testAgencerVide() throws Exception {
        diag.agencer(); // Agencer sans données
        assertTrue("La liste des formes doit être vide si aucune donnée", getFormesInternes().isEmpty());
    }

    @Test
    public void testMultiplesSeries() throws Exception {
        diag.ajouterDonnees("2010", 100, 100);
        diag.ajouterDonnees("2020", 100, 100);
        diag.agencer();
        List<IForme> formes = getFormesInternes();
        // Vérifie qu'on a bien traité les deux années (étiquettes texte)
        long nbTextes = formes.stream().filter(f -> f instanceof Texte).count();
        assertTrue(nbTextes >= 3); // Titre + 2010 + 2020
    }
}