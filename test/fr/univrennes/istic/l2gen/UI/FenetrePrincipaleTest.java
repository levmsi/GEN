package fr.univrennes.istic.l2gen.UI;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import fr.univrennes.istic.l2gen.ui.FenetrePrincipale;

import static org.junit.Assert.*;

import javax.swing.*;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public class FenetrePrincipaleTest {

    private FenetrePrincipale fenetre;

    /**
     * Instanciation de la fenêtre avant chaque test.
     * L'initialisation se fait sur l'Event Dispatch Thread (EDT) pour respecter les règles de Swing.
     */
    @Before
    public void setUp() throws InterruptedException, InvocationTargetException {
        SwingUtilities.invokeAndWait(() -> {
            fenetre = new FenetrePrincipale();
            // pack() permet d'initialiser les dimensions des composants sans afficher la fenêtre,
            // ce qui évite l'apparition de fenêtres "fantômes" pendant l'exécution des tests.
            fenetre.pack();
        });
    }

    /**
     * Libération des ressources après chaque test.
     */
    @After
    public void tearDown() throws InterruptedException, InvocationTargetException {
        SwingUtilities.invokeAndWait(() -> {
            if (fenetre != null) {
                fenetre.dispose();
            }
        });
    }

    /**
     * Méthode utilitaire utilisant la Réflexion (Reflection API) pour accéder 
     * aux attributs privés de la classe FenetrePrincipale sans la modifier.
     */
    @SuppressWarnings("unchecked")
    private <T> T getPrivateField(String fieldName) throws Exception {
        Field field = FenetrePrincipale.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        return (T) field.get(fenetre);
    }

    @Test
    public void testInitialisationFenetre() {
        assertEquals("Le titre de la fenêtre est incorrect.", "DVF Analytics Pro - 2024", fenetre.getTitle());
        assertEquals("La fermeture de la fenêtre devrait arrêter l'application.", JFrame.EXIT_ON_CLOSE, fenetre.getDefaultCloseOperation());
    }

    @Test
    public void testPlaceholderParDefaut() throws Exception {
        JTextField txtLocalisation = getPrivateField("txtLocalisationSaisie");
        JRadioButton radioVille = getPrivateField("radioVille");

        assertTrue("Le filtre 'Villes' doit être sélectionné par défaut.", radioVille.isSelected());
        assertEquals("Le placeholder initial pour 'Villes' est incorrect.", "Ex: Rennes, Paris, Lyon...", txtLocalisation.getText());
    }

    @Test
    public void testChangementRadioMetAjourPlaceholder() throws Exception {
        JTextField txtLocalisation = getPrivateField("txtLocalisationSaisie");
        JRadioButton radioDept = getPrivateField("radioDept");

        SwingUtilities.invokeAndWait(() -> radioDept.doClick());

        assertEquals("Le placeholder aurait dû s'adapter pour demander un département.", "Ex: 35, Morbihan, 75...", txtLocalisation.getText());
    }

    @Test
    public void testMiseAJourPrevisualisationStatistique() throws Exception {
        JComboBox<String> comboStatistique = getPrivateField("comboStatistique");
        JLabel labelResume = getPrivateField("labelResumeHtml");

        String nouvelleStatistique = "Répartition par Plages de Prix";
        SwingUtilities.invokeAndWait(() -> comboStatistique.setSelectedItem(nouvelleStatistique));

        assertTrue("L'aperçu HTML dynamique devrait contenir la statistique sélectionnée.", labelResume.getText().contains(nouvelleStatistique));
    }

    @Test
    public void testMiseAJourPrevisualisationGraphique() throws Exception {
        JComboBox<String> comboTypeGraphique = getPrivateField("comboTypeGraphique");
        JLabel labelImage = getPrivateField("labelImageApercu");

        SwingUtilities.invokeAndWait(() -> comboTypeGraphique.setSelectedItem("Diagramme en Barres"));

        assertNull("Si le graphique n'est pas un camembert, l'icône de démonstration doit être retirée.", labelImage.getIcon());
    }
}