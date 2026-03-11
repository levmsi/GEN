package fr.univrennes.istic.l2gen.projet;

import fr.univrennes.istic.l2gen.geometrie.Groupe;
import fr.univrennes.istic.l2gen.visustats.Camembert;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.swing.*;

public class Navigateur extends JFrame {

    private JLabel labelImage;
    private JLabel labelInfosSecteur;

    public Navigateur() {
        setTitle("Visualisation du Camembert - Swing");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ==========================================
        // 1. CRÉATION DU CAMEMBERT ET SAUVEGARDE SVG (VOTRE CODE)
        // ==========================================
        Groupe camembertGroupe = new Groupe();
        Camembert q = new Camembert(50, 50, 100);
        q.ajouterSecteur("red", 0.25);
        q.ajouterSecteur("blue", 0.5);
        q.ajouterSecteur("green", 0.25);
        q.tourner(45);
        camembertGroupe.ajouter(q.redimensionner(2, 2));

        sauvegarderEnSVG(camembertGroupe, "camembert.svg");

        // ==========================================
        // 2. INTERFACE GRAPHIQUE SWING
        // ==========================================
        JPanel panneauImage = new JPanel(new BorderLayout());

        // AU LIEU DE CHARGER UN FICHIER, ON CRÉE L'IMAGE EN MÉMOIRE !
        ImageIcon iconCamembert = new ImageIcon(creerImageCamembertMemoire());
        
        labelImage = new JLabel(iconCamembert);
        panneauImage.add(labelImage, BorderLayout.CENTER);

        labelImage.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                simulerDetectionSecteur(e.getX(), e.getY());
            }
        });

        JPanel panneauInfos = new JPanel();
        panneauInfos.setLayout(new BoxLayout(panneauInfos, BoxLayout.Y_AXIS));
        panneauInfos.setBorder(BorderFactory.createTitledBorder("Informations du Graphique"));

        labelInfosSecteur = new JLabel("Cliquez sur une partie du camembert.");
        labelInfosSecteur.setAlignmentX(Component.CENTER_ALIGNMENT);
        panneauInfos.add(Box.createVerticalStrut(20));
        panneauInfos.add(labelInfosSecteur);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panneauImage, panneauInfos);
        splitPane.setDividerLocation(600); 
        
        add(splitPane);
    }

    /**
     * MAGIE SWING : On dessine le camembert pixel par pixel en mémoire.
     * C'est l'équivalent Java d'une image PNG générée à la volée.
     */
    private BufferedImage creerImageCamembertMemoire() {
        // On crée une image vide (avec fond transparent = ARGB) de 500x500 pixels
        BufferedImage image = new BufferedImage(500, 500, BufferedImage.TYPE_INT_ARGB);
        
        // On récupère le pinceau de Java
        Graphics2D g2d = image.createGraphics();
        
        // On active l'anti-aliasing pour que les bords soient lisses (pas de pixels moches)
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Paramètres du camembert (centré dans l'image de 500x500)
        int x = 50, y = 50, largeur = 400, hauteur = 400;
        int angleDepart = 45; // Equivalent au q.tourner(45)

        // Secteur Rouge (0.25 = 25% de 360° = 90°)
        g2d.setColor(Color.RED);
        g2d.fillArc(x, y, largeur, hauteur, angleDepart, 90);
        
        // Secteur Bleu (0.50 = 50% de 360° = 180°)
        angleDepart += 90; // On décale le point de départ
        g2d.setColor(Color.BLUE);
        g2d.fillArc(x, y, largeur, hauteur, angleDepart, 180);

        // Secteur Vert (0.25 = 25% de 360° = 90°)
        angleDepart += 180;
        g2d.setColor(Color.GREEN);
        g2d.fillArc(x, y, largeur, hauteur, angleDepart, 90);

        // On libère le pinceau
        g2d.dispose();

        return image;
    }

    private void sauvegarderEnSVG(Groupe groupe, String nomFichier) {
        try {
            String contenuSvg = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"600\" height=\"600\">\n"
                              + groupe.enSVG() + "\n" 
                              + "</svg>";
            Path cheminFichier = Paths.get(nomFichier);
            Files.writeString(cheminFichier, contenuSvg);
            System.out.println("✅ Fichier SVG généré : " + cheminFichier.toAbsolutePath());
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la création du SVG : " + e.getMessage());
        }
    }

    private void simulerDetectionSecteur(int x, int y) {
        labelInfosSecteur.setText("Clic aux coordonnées : X=" + x + ", Y=" + y);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Navigateur().setVisible(true);
        });
    }
}