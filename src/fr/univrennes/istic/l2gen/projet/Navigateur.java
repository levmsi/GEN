package fr.univrennes.istic.l2gen.projet;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Navigateur extends JFrame {

    private JLabel labelCarte;
    private JLabel labelInfosRégion;

    public Navigateur() {
        setTitle("Navigateur des Régions de France - Swing");
        setSize(900, 700); // Taille ajustée pour cette carte plus petite
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 1. Créer le panneau de la carte
        JPanel panneauCarte = new JPanel();
        panneauCarte.setLayout(new BorderLayout());

        ImageIcon iconCarte = chargerImageIconDepuisInternet();
        
        if (iconCarte != null) {
            labelCarte = new JLabel(iconCarte);
            panneauCarte.add(labelCarte, BorderLayout.CENTER);

            // 2. Ajouter l'interactivité
            labelCarte.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    simulerDetectionRégion(e.getX(), e.getY());
                }
            });
        } else {
            labelCarte = new JLabel("Erreur lors du chargement de l'image.", SwingConstants.CENTER);
            panneauCarte.add(labelCarte, BorderLayout.CENTER);
        }

        // 3. Créer le panneau d'information
        JPanel panneauInfos = new JPanel();
        panneauInfos.setLayout(new BoxLayout(panneauInfos, BoxLayout.Y_AXIS));
        panneauInfos.setBorder(BorderFactory.createTitledBorder("Informations Régionales"));

        labelInfosRégion = new JLabel("Cliquez sur une région pour voir ses détails.");
        labelInfosRégion.setAlignmentX(Component.CENTER_ALIGNMENT);
        panneauInfos.add(Box.createVerticalStrut(20));
        panneauInfos.add(labelInfosRégion);

        // 4. Créer un JSplitPane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panneauCarte, panneauInfos);
        splitPane.setDividerLocation(650); // Marge pour l'image (l'image d'origine fait 645px de large)
        
        add(splitPane);
    }

    private void simulerDetectionRégion(int x, int y) {
        // Affiche les coordonnées pour vous aider à délimiter vos régions plus tard
        String region = "Coordonnées cliquées : X=" + x + ", Y=" + y;
        labelInfosRégion.setText("Région : " + region);
    }

    /**
     * Méthode robuste pour télécharger une image en contournant les sécurités de base des serveurs
     */
    private ImageIcon chargerImageIconDepuisInternet() {
        try {
            // On utilise l'URL spéciale de Wikimedia qui redirige directement vers le vrai fichier PNG
            URL imgUrl = new URL("https://commons.wikimedia.org/wiki/Special:FilePath/Carte_France_geo_dep.png");
            
            // On ouvre une connexion explicite
            HttpURLConnection connection = (HttpURLConnection) imgUrl.openConnection();
            
            // TRÈS IMPORTANT : On dit à Wikipédia qu'on est un navigateur (Mozilla) sinon il nous bloque
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");
            
            // On télécharge et on lit l'image de manière synchrone (le programme attend que ce soit fini)
            InputStream in = connection.getInputStream();
            Image image = ImageIO.read(in);
            
            if (image != null) {
                return new ImageIcon(image);
            } else {
                return null;
            }
            
        } catch (Exception e) {
            System.err.println("Impossible de charger l'image : ");
            e.printStackTrace(); // Ceci affichera l'erreur exacte dans votre console
            return null;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Navigateur().setVisible(true);
        });
    }
}