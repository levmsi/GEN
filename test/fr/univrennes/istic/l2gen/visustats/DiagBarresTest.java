package test.fr.univrennes.istic.l2gen.visustats;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import fr.univrennes.istic.l2gen.visustats.DiagBarres;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;
import java.util.List;
import java.lang.reflect.Field;

public class DiagBarresTest {

    private DiagBarres diag;

    @Before
    public void setUp() {
        diag = new DiagBarres("Test Diagramme");
    }

    /**
     * Utilitaire pour accéder à la liste privée 'formes' de la classe mère Groupe
     */
    private List<?> getFormes() throws Exception {
        Field field = diag.getClass().getSuperclass().getDeclaredField("formes");
        field.setAccessible(true);
        return (List<?>) field.get(diag);
    }

    @Test
    public void testAjouterDonnees() {
        diag.ajouterDonnees("2010", 100.0, 200.0);
        // On vérifie que la méthode retourne bien l'objet (API fluente)
        IDataVisualiseur retour = diag.ajouterDonnees("2020", 300.0);
        assertNotNull(retour);
        assertEquals(diag, retour);
    }

    @Test
    public void testAgencer() throws Exception {
        diag.ajouterDonnees("2010", 10000.0, 5000.0);
        diag.legender("Cat1", "Cat2");
        diag.agencer();

        List<?> formes = getFormes();
        
        // On vérifie qu'on a généré des formes
        // Titre + 2 segments de barre + 1 étiquette année + 2 axes + 2 graduations + légende...
        assertFalse("La liste des formes ne doit pas être vide après agencer()", formes.isEmpty());
        
        // Vérifie la présence de rectangles (segments de barres)
        long nbRectangles = formes.stream()
                .filter(f -> f.getClass().getSimpleName().equals("Rectangle"))
                .count();
        assertTrue("Il devrait y avoir au moins 2 rectangles pour les données", nbRectangles >= 2);
    }

    @Test
    public void testColorier() throws Exception {
        diag.ajouterDonnees("2010", 100.0);
        diag.colorier("pink");
        diag.agencer();
        
        String svg = diag.enSVG();
        assertTrue("Le SVG devrait contenir la couleur personnalisée", svg.contains("fill=\"pink\""));
    }

    @Test
    public void testLegender() throws Exception {
        diag.ajouterDonnees("2010", 100.0);
        diag.legender("MaLegendeSpecifique");
        diag.agencer();
        
        String svg = diag.enSVG();
        assertTrue("Le SVG devrait contenir le texte de la légende", svg.contains("MaLegendeSpecifique"));
    }

    @Test
    public void testSetOptions() {
        // La méthode actuelle ne fait rien mais doit retourner l'instance
        IDataVisualiseur retour = diag.setOptions("option1");
        assertEquals(diag, retour);
    }

    @Test
    public void testNettoyer() throws Exception {
        diag.ajouterDonnees("2010", 100.0);
        diag.agencer();
        int nbFormesPremierAppel = getFormes().size();
        
        // Deuxième appel à agencer
        diag.agencer();
        int nbFormesSecondAppel = getFormes().size();
        
        assertEquals("La liste devrait être vidée avant de ré-agencer", nbFormesPremierAppel, nbFormesSecondAppel);
    }
}