package fr.univrennes.istic.l2gen.ui;

import fr.univrennes.istic.l2gen.dvf.ExtracteurDATA;
import fr.univrennes.istic.l2gen.dvf.ExtracteurDATA.Transaction;
import fr.univrennes.istic.l2gen.dvf.MoteurFiltres;
import fr.univrennes.istic.l2gen.dvf.MoteurFiltres.CritereTri;

// Imports de vos nouvelles classes de graphiques
import fr.univrennes.istic.l2gen.visustats.DiagCamemberts;
import fr.univrennes.istic.l2gen.visustats.DiagBarres;
import fr.univrennes.istic.l2gen.visustats.DiagColonnes;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FenetrePrincipale extends JFrame {

    // ==========================================
    // PALETTE DE COULEURS
    // ==========================================
    private final Color COLOR_BG_APP = new Color(244, 247, 252);
    private final Color COLOR_PANEL_BG = Color.WHITE;
    private final Color COLOR_HEADER = new Color(13, 71, 161);
    private final Color COLOR_PRIMARY = new Color(25, 118, 210);
    private final Color COLOR_BUTTON_BG = new Color(144, 202, 249);
    private final Color COLOR_TEXT_MAIN = new Color(33, 33, 33);
    private final Color COLOR_TEXT_MUTED = new Color(158, 158, 158);
    private final Color COLOR_BORDER = new Color(224, 230, 237);

    // --- Composants ---
    private JRadioButton radioVille, radioDept, radioRegion;
    private JTextField txtLocalisationSaisie;
    private String placeholderActuel = "";
    private JTextField txtPrixMin, txtPrixMax;
    private JComboBox<String> comboTypeBien, comboSurfaceHab, comboStatistique, comboTypeGraphique;
    private JLabel labelResumeHtml;
    private JLabel labelImageApercu;

    // --- Données globales ---
    private List<Transaction> donneesGlobales = new ArrayList<>();

    public FenetrePrincipale() {
        setTitle("DVF Analytics Pro - 2024");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(COLOR_BG_APP);
        setLayout(new BorderLayout(20, 20));

        // 1. HEADER
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(COLOR_HEADER);
        panelHeader.setBorder(new EmptyBorder(15, 25, 15, 25));
        JLabel labelTitreApp = new JLabel("DVF Analytics Dashboard");
        labelTitreApp.setFont(new Font("Segoe UI", Font.BOLD, 24));
        labelTitreApp.setForeground(Color.WHITE);
        JLabel labelStatus = new JLabel("● Base de données 2024");
        labelStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        labelStatus.setForeground(new Color(165, 214, 167));
        panelHeader.add(labelTitreApp, BorderLayout.WEST);
        panelHeader.add(labelStatus, BorderLayout.EAST);
        add(panelHeader, BorderLayout.NORTH);

        // 2. ZONE CENTRALE (Aperçu)
        JPanel panneauCentreWrapper = new JPanel(new BorderLayout());
        panneauCentreWrapper.setBackground(COLOR_BG_APP);
        panneauCentreWrapper.setBorder(new EmptyBorder(0, 25, 25, 0));
        JPanel panneauCentre = new JPanel(new BorderLayout());
        panneauCentre.setBackground(COLOR_PANEL_BG);
        panneauCentre.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COLOR_BORDER, 1, true), new EmptyBorder(20, 20, 20, 20)
        ));
        labelResumeHtml = new JLabel();
        labelResumeHtml.setVerticalAlignment(SwingConstants.TOP);
        panneauCentre.add(labelResumeHtml, BorderLayout.NORTH);
        labelImageApercu = new JLabel("", SwingConstants.CENTER);
        panneauCentre.add(labelImageApercu, BorderLayout.CENTER);
        panneauCentreWrapper.add(panneauCentre, BorderLayout.CENTER);
        add(panneauCentreWrapper, BorderLayout.CENTER);

        // 3. PANNEAU LATÉRAL (Filtres)
        JPanel panneauFiltres = new JPanel();
        panneauFiltres.setLayout(new BoxLayout(panneauFiltres, BoxLayout.Y_AXIS));
        panneauFiltres.setBackground(COLOR_PANEL_BG);
        panneauFiltres.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Localisation
        JPanel panelLoc = creerPanelCategorie("📍 Échelle d'Analyse");
        radioVille  = creerRadio("Villes",  true);
        radioDept   = creerRadio("Dép.",    false);
        radioRegion = creerRadio("Régions", false);
        ButtonGroup grpLoc = new ButtonGroup();
        grpLoc.add(radioVille); grpLoc.add(radioDept); grpLoc.add(radioRegion);
        JPanel panelRadios = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelRadios.setBackground(COLOR_PANEL_BG);
        panelRadios.add(radioVille); panelRadios.add(radioDept); panelRadios.add(radioRegion);
        panelLoc.add(panelRadios);
        txtLocalisationSaisie = creerTextField();
        panelLoc.add(Box.createVerticalStrut(10));
        panelLoc.add(txtLocalisationSaisie);
        panneauFiltres.add(panelLoc);
        panneauFiltres.add(Box.createVerticalStrut(15));

        // Finances
        JPanel panelFinances = creerPanelCategorie("💶 Filtres Financiers");
        panelFinances.add(creerLabel("Prix Minimum (€) :"));
        txtPrixMin = creerTextField();
        panelFinances.add(txtPrixMin);
        panelFinances.add(Box.createVerticalStrut(10));
        panelFinances.add(creerLabel("Prix Maximum (€) :"));
        txtPrixMax = creerTextField();
        panelFinances.add(txtPrixMax);
        panneauFiltres.add(panelFinances);
        panneauFiltres.add(Box.createVerticalStrut(15));

        // Bâtiment
        JPanel panelBatiment = creerPanelCategorie("🏠 Caractéristiques Bâtiment");
        panelBatiment.add(creerLabel("Type de bien :"));
        comboTypeBien = creerComboBox(new String[]{"Tous les types", "Appartement", "Maison", "Local Industriel", "Dépendance"});
        panelBatiment.add(comboTypeBien);
        panelBatiment.add(Box.createVerticalStrut(10));
        panelBatiment.add(creerLabel("Surface de Terrain Minimum :"));
        comboSurfaceHab = creerComboBox(new String[]{"Toutes surfaces", "> 30m²", "> 50m²", "> 100m²", "> 500m²"});
        panelBatiment.add(comboSurfaceHab);
        panneauFiltres.add(panelBatiment);
        panneauFiltres.add(Box.createVerticalStrut(15));

        // Analyse
        JPanel panelAnalyse = creerPanelCategorie("📊 Paramètres du Rapport");
        panelAnalyse.add(creerLabel("Métrique à analyser :"));
        comboStatistique = creerComboBox(new String[]{"Prix au m² (Moyen/Médian)", "Distribution des valeurs", "Volume de ventes par mois", "Typologie des biens vendus"});
        panelAnalyse.add(comboStatistique);
        panelAnalyse.add(Box.createVerticalStrut(10));
        panelAnalyse.add(creerLabel("Type de graphique :"));
        comboTypeGraphique = creerComboBox(new String[]{"Camembert", "Diagramme en Barres", "Diagramme en Colonnes"});
        panelAnalyse.add(comboTypeGraphique);
        panneauFiltres.add(panelAnalyse);
        panneauFiltres.add(Box.createVerticalStrut(25));

        // Bouton d'action
        JButton btnGenerer = new JButton("GÉNÉRER LE RAPPORT HTML/SVG");
        btnGenerer.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnGenerer.setBackground(COLOR_BUTTON_BG);
        btnGenerer.setForeground(Color.BLACK);
        btnGenerer.setFocusPainted(false);
        btnGenerer.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnGenerer.setBorder(new EmptyBorder(12, 10, 12, 10));
        btnGenerer.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnGenerer.setMaximumSize(new Dimension(Short.MAX_VALUE, 45));
        
        btnGenerer.addActionListener(e -> genererRapportHTML());
        
        panneauFiltres.add(btnGenerer);

        // ScrollPane
        JPanel panelDroitWrapper = new JPanel(new BorderLayout());
        panelDroitWrapper.setBackground(COLOR_BG_APP);
        panelDroitWrapper.setBorder(new EmptyBorder(0, 0, 25, 25));
        JScrollPane scrollPane = new JScrollPane(panneauFiltres);
        scrollPane.setPreferredSize(new Dimension(360, 0));
        scrollPane.setBorder(new LineBorder(COLOR_BORDER, 1, true));
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        panelDroitWrapper.add(scrollPane, BorderLayout.CENTER);
        add(panelDroitWrapper, BorderLayout.EAST);

        setupPlaceholderLogic();
        setupLiveUpdateListeners();
        mettreAJourPrevisualisation();

        chargerDonneesInitiales();
    }

    // ==========================================
    // MÉTHODES DE LIAISON DES DONNÉES
    // ==========================================

    private void chargerDonneesInitiales() {
        Thread chargementThread = new Thread(() -> {
            try {
                donneesGlobales = ExtracteurDATA.chargerFichier("ValeursFoncieres-2024.txt");
                if (donneesGlobales.isEmpty()) {
                    SwingUtilities.invokeLater(() -> 
                        JOptionPane.showMessageDialog(FenetrePrincipale.this, 
                            "Attention : Le fichier de données n'a pas été trouvé ou est vide.", 
                            "Données introuvables", JOptionPane.WARNING_MESSAGE)
                    );
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        chargementThread.start();
    }

    /**
     * Cette méthode relie l'interface à VOS classes de graphiques.
     */
    private void genererRapportHTML() {
        if (donneesGlobales == null || donneesGlobales.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Les données sont en cours de chargement ou le fichier est introuvable.", "Veuillez patienter", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 1. Récupération des filtres de l'interface
        boolean isVille = radioVille.isSelected();
        String nomZone = txtLocalisationSaisie.getText().trim();
        if (nomZone.equals(placeholderActuel)) nomZone = "";

        String prixMin = txtPrixMin.getText().trim();
        String prixMax = txtPrixMax.getText().trim();

        String typeBien = (String) comboTypeBien.getSelectedItem();
        if (comboTypeBien.getSelectedIndex() == 0) typeBien = "Tous";

        String surfaceMin = "0";
        int surfaceIndex = comboSurfaceHab.getSelectedIndex();
        if (surfaceIndex == 1) surfaceMin = "30";
        else if (surfaceIndex == 2) surfaceMin = "50";
        else if (surfaceIndex == 3) surfaceMin = "100";
        else if (surfaceIndex == 4) surfaceMin = "500";

        // 2. Application des filtres métier
        List<Transaction> transactionsFiltrees = MoteurFiltres.appliquerFiltres(
            donneesGlobales, isVille, nomZone, prixMin, prixMax, typeBien, surfaceMin
        );

        if (transactionsFiltrees.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aucune transaction ne correspond à vos filtres actuels.\nEssayez d'élargir vos critères.", "Aucun résultat", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // 3. Tri
        MoteurFiltres.trierTransactions(transactionsFiltrees, CritereTri.PRIX, true);

        // ==========================================================
        // 4. CONNEXION À VOS NOUVEAUX DIAGRAMMES
        // ==========================================================
        String choixGraphique = (String) comboTypeGraphique.getSelectedItem();
        String codeSvgGenere = ""; // Le code SVG que vos classes vont produire

        // On instancie la bonne classe selon le choix de l'utilisateur !
        if (choixGraphique.equals("Camembert")) {
            // Hypothèse: DiagCamemberts a une méthode pour générer le SVG à partir des transactions
            // ex: codeSvgGenere = new DiagCamemberts(transactionsFiltrees).genererSVG();
            // (À ADAPTER LÉGÈREMENT SELON LA MÉTHODE QUE VOS COLLÈGUES ONT CODÉ)
        } 
        else if (choixGraphique.equals("Diagramme en Barres")) {
            // codeSvgGenere = new DiagBarres(transactionsFiltrees).genererSVG();
        } 
        else if (choixGraphique.equals("Diagramme en Colonnes")) {
            // codeSvgGenere = new DiagColonnes(transactionsFiltrees).genererSVG();
        }

        String titreDuRapport = "Analyse DVF - " + (nomZone.isEmpty() ? "National" : nomZone);
        
        // On envoie le résultat filtré (et potentiellement le code SVG) au générateur HTML
        GenerateurHTML.genererEtOuvrirHTML(transactionsFiltrees, titreDuRapport);

        // Ouverture du fichier (Correction bug Fac)
        forcerOuvertureNavigateur(new File("visualisation.html"));
    }

    private void forcerOuvertureNavigateur(File htmlFile) {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            if (os.contains("nix") || os.contains("nux") || os.contains("aix")) {
                Runtime.getRuntime().exec(new String[]{"firefox", htmlFile.getAbsolutePath()});
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de l'ouverture : " + e.getMessage());
        }
    }

    // ==========================================
    // UI ET PRÉVISUALISATION
    // ==========================================
    
    private void mettreAJourPrevisualisation() {
        // ... (Le code du tableau HTML reste identique, je le garde pour la propreté)
        StringBuilder html = new StringBuilder("<html><body style='font-family: \"Segoe UI\", sans-serif; padding: 10px; color: #333;'>");
        html.append("<h2 style='color: #0D47A1; margin-bottom: 5px; font-weight: 600;'>Aperçu des données du rapport</h2>");
        html.append("<p style='color: #7f8c8d; font-size: 11px; margin-top: 0;'>Les graphiques complets seront générés dans le fichier HTML final.</p>");
        html.append("<table style='width: 100%; border-collapse: collapse; margin-top: 15px;'>");
        java.util.function.BiConsumer<String, String> addRow = (label, valeur) -> {
            html.append("<tr><td style='padding: 6px 0; border-bottom: 1px solid #eee; width: 40%;'><b>")
                .append(label).append("</b></td>")
                .append("<td style='padding: 6px 0; border-bottom: 1px solid #eee; color: #1565C0;'>")
                .append(valeur).append("</td></tr>");
        };

        String typeLoc = radioVille.isSelected() ? "Villes" : (radioDept.isSelected() ? "Départements" : "Régions");
        String locTexte = txtLocalisationSaisie.getText().trim();
        if (!locTexte.isEmpty() && !locTexte.equals(placeholderActuel)) addRow.accept("Zone ciblée (" + typeLoc + ")", locTexte);
        
        String pMin = txtPrixMin.getText().trim();
        String pMax = txtPrixMax.getText().trim();
        if (!pMin.isEmpty() || !pMax.isEmpty()) {
            String fourchette = (pMin.isEmpty() ? "0" : pMin) + " € à " + (pMax.isEmpty() ? "Sans limite" : pMax) + " €";
            addRow.accept("Budget", fourchette);
        }

        if (comboTypeBien.getSelectedIndex() > 0) addRow.accept("Type de bien", (String) comboTypeBien.getSelectedItem());
        if (comboSurfaceHab.getSelectedIndex() > 0) addRow.accept("Surface minimum", (String) comboSurfaceHab.getSelectedItem());

        addRow.accept("Indicateur calculé", (String) comboStatistique.getSelectedItem());
        addRow.accept("Format visuel", (String) comboTypeGraphique.getSelectedItem());

        html.append("</table></body></html>");
        labelResumeHtml.setText(html.toString());

        // On appelle la fonction de dessin de l'aperçu
        labelImageApercu.setIcon(new ImageIcon(genererApercuDepuisVosClasses()));
        labelImageApercu.setText("");
    }

    /**
     * C'EST ICI QUE VOS COLLÈGUES PEUVENT BRANCHER LEUR CODE DE DESSIN JAVA2D !
     */
    private BufferedImage genererApercuDepuisVosClasses() {
        BufferedImage image = new BufferedImage(350, 350, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        String choixGraphique = (String) comboTypeGraphique.getSelectedItem();

        // -----------------------------------------------------------
        // TODO POUR TES COLLÈGUES (Si vous voulez un vrai aperçu Swing) :
        // Si vos objets géométriques (Cercle, Rectangle) ont une méthode dessiner(Graphics2D g),
        // c'est ici qu'il faut les appeler !
        // Exemple :
        // if (choixGraphique.equals("Camembert")) {
        //     DiagCamemberts diag = new DiagCamemberts(transactionsActuelles);
        //     for(IForme forme : diag.getFormes()) { forme.dessiner(g2d); }
        // }
        // -----------------------------------------------------------

        // EN ATTENDANT, voici un aperçu factice mais adapté au choix de la combobox :
        g2d.setColor(new Color(30, 136, 229));
        
        if (choixGraphique.equals("Camembert")) {
            g2d.fillArc(50, 50, 250, 250, 0, 180);
            g2d.setColor(new Color(144, 202, 249));
            g2d.fillArc(50, 50, 250, 250, 180, 100);
            g2d.setColor(new Color(21, 101, 192));
            g2d.fillArc(50, 50, 250, 250, 280, 80);
        } 
        else if (choixGraphique.equals("Diagramme en Barres")) {
            g2d.fillRect(50, 50, 200, 40);
            g2d.setColor(new Color(144, 202, 249));
            g2d.fillRect(50, 120, 150, 40);
            g2d.setColor(new Color(21, 101, 192));
            g2d.fillRect(50, 190, 250, 40);
        }
        else if (choixGraphique.equals("Diagramme en Colonnes")) {
            g2d.fillRect(80, 100, 40, 200);
            g2d.setColor(new Color(144, 202, 249));
            g2d.fillRect(150, 50, 40, 250);
            g2d.setColor(new Color(21, 101, 192));
            g2d.fillRect(220, 150, 40, 150);
        }

        g2d.dispose();
        return image;
    }

    // ==========================================
    // UTILITAIRES DE CRÉATION UI (INCHANGÉS)
    // ==========================================
    private JPanel creerPanelCategorie(String titre) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(COLOR_PANEL_BG);
        TitledBorder border = BorderFactory.createTitledBorder(new LineBorder(COLOR_BORDER, 1), titre);
        border.setTitleFont(new Font("Segoe UI", Font.BOLD, 13));
        border.setTitleColor(COLOR_PRIMARY);
        border.setTitlePosition(TitledBorder.TOP);
        panel.setBorder(BorderFactory.createCompoundBorder(border, new EmptyBorder(10, 10, 10, 10)));
        return panel;
    }

    private JLabel creerLabel(String texte) {
        JLabel label = new JLabel(texte);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        label.setForeground(COLOR_TEXT_MAIN);
        return label;
    }

    private JRadioButton creerRadio(String texte, boolean selectionne) {
        JRadioButton radio = new JRadioButton(texte, selectionne);
        radio.setBackground(COLOR_PANEL_BG);
        radio.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        radio.setForeground(COLOR_TEXT_MAIN);
        return radio;
    }

    private JTextField creerTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(new LineBorder(new Color(200, 200, 200), 1), new EmptyBorder(6, 8, 6, 8)));
        field.setMaximumSize(new Dimension(Short.MAX_VALUE, 32));
        return field;
    }

    private JComboBox<String> creerComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setMaximumSize(new Dimension(Short.MAX_VALUE, 32));
        return combo;
    }

    private void setupPlaceholderLogic() {
        Runnable updatePlaceholderText = () -> {
            if (radioVille.isSelected())       placeholderActuel = "Ex: Rennes, Paris, Lyon...";
            else if (radioDept.isSelected())   placeholderActuel = "Ex: 35, Morbihan, 75...";
            else if (radioRegion.isSelected()) placeholderActuel = "Ex: Bretagne, Ile-de-France...";
            
            txtLocalisationSaisie.setForeground(COLOR_TEXT_MUTED);
            txtLocalisationSaisie.setText(placeholderActuel);
            mettreAJourPrevisualisation(); 
        };
        ActionListener radioListener = e -> updatePlaceholderText.run();
        radioVille.addActionListener(radioListener);
        radioDept.addActionListener(radioListener);
        radioRegion.addActionListener(radioListener);
        txtLocalisationSaisie.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (txtLocalisationSaisie.getText().equals(placeholderActuel)) {
                    txtLocalisationSaisie.setText("");
                    txtLocalisationSaisie.setForeground(COLOR_TEXT_MAIN);
                }
            }
            public void focusLost(FocusEvent e) {
                if (txtLocalisationSaisie.getText().trim().isEmpty()) {
                    txtLocalisationSaisie.setForeground(COLOR_TEXT_MUTED);
                    txtLocalisationSaisie.setText(placeholderActuel);
                }
            }
        });
        updatePlaceholderText.run();
    }

    private void setupLiveUpdateListeners() {
        DocumentListener docListener = new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { mettreAJourPrevisualisation(); }
            public void removeUpdate(DocumentEvent e)  { mettreAJourPrevisualisation(); }
            public void changedUpdate(DocumentEvent e) { mettreAJourPrevisualisation(); }
        };
        txtLocalisationSaisie.getDocument().addDocumentListener(docListener);
        txtPrixMin.getDocument().addDocumentListener(docListener);
        txtPrixMax.getDocument().addDocumentListener(docListener);
        ActionListener comboListener = e -> mettreAJourPrevisualisation();
        comboTypeBien.addActionListener(comboListener);
        comboSurfaceHab.addActionListener(comboListener);
        comboStatistique.addActionListener(comboListener);
        comboTypeGraphique.addActionListener(comboListener);
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        SwingUtilities.invokeLater(() -> new FenetrePrincipale().setVisible(true));
    }
}