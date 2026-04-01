package fr.univrennes.istic.l2gen.ui;

import fr.univrennes.istic.l2gen.dvf.ExtracteurDATA;
import fr.univrennes.istic.l2gen.dvf.ExtracteurDATA.Transaction;
import fr.univrennes.istic.l2gen.dvf.MoteurFiltres;
import fr.univrennes.istic.l2gen.dvf.MoteurFiltres.CritereTri;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class FenetrePrincipale extends JFrame {

    private final Color COLOR_BG_APP = new Color(244, 247, 252);
    private final Color COLOR_PANEL_BG = Color.WHITE;
    private final Color COLOR_HEADER = new Color(13, 71, 161);
    private final Color COLOR_PRIMARY = new Color(25, 118, 210);
    private final Color COLOR_BUTTON_BG = new Color(144, 202, 249);
    private final Color COLOR_TEXT_MAIN = new Color(33, 33, 33);
    private final Color COLOR_TEXT_MUTED = new Color(158, 158, 158);
    private final Color COLOR_BORDER = new Color(224, 230, 237);

    private JRadioButton radioVille, radioDept, radioRegion;
    private JTextField txtLocalisationSaisie;
    private String placeholderActuel = "";
    private JTextField txtPrixMin, txtPrixMax;
    private JComboBox<String> comboTypeBien, comboSurfaceHab, comboStatistique, comboTypeGraphique;
    private JLabel labelResumeHtml;
    private JLabel labelImageApercu;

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

        // 2. ZONE CENTRALE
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

        // 3. PANNEAU LATÉRAL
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
        comboTypeBien = creerComboBox(new String[]{"Tous", "Appartement", "Maison", "Local Industriel", "Dépendance"});
        panelBatiment.add(comboTypeBien);
        panelBatiment.add(Box.createVerticalStrut(10));
        panelBatiment.add(creerLabel("Surface de Terrain Minimum :"));
        comboSurfaceHab = creerComboBox(new String[]{"Toutes surfaces", "> 30m²", "> 50m²", "> 100m²", "> 500m²"});
        panelBatiment.add(comboSurfaceHab);
        panneauFiltres.add(panelBatiment);
        panneauFiltres.add(Box.createVerticalStrut(15));

        // Analyse (MODIFIÉ ICI)
        JPanel panelAnalyse = creerPanelCategorie("📊 Paramètres du Rapport");
        panelAnalyse.add(creerLabel("Métrique à analyser :"));
        comboStatistique = creerComboBox(new String[]{"Répartition par Type de bien", "Répartition par Plages de Prix", "Répartition par Plages de Surface"});
        panelAnalyse.add(comboStatistique);
        panelAnalyse.add(Box.createVerticalStrut(10));
        panelAnalyse.add(creerLabel("Type de graphique :"));
        comboTypeGraphique = creerComboBox(new String[]{
            "Camembert", 
            "Diagramme en Barres", 
            "Diagramme en Colonnes"
        });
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

        JPanel panelDroitWrapper = new JPanel(new BorderLayout());
        panelDroitWrapper.setBackground(COLOR_BG_APP);
        panelDroitWrapper.setBorder(new EmptyBorder(0, 0, 25, 25));
        JScrollPane scrollPane = new JScrollPane(panneauFiltres);
        scrollPane.setPreferredSize(new Dimension(360, 0));
        scrollPane.setBorder(new LineBorder(COLOR_BORDER, 1, true));
        panelDroitWrapper.add(scrollPane, BorderLayout.CENTER);
        add(panelDroitWrapper, BorderLayout.EAST);

        setupPlaceholderLogic();
        setupLiveUpdateListeners();
        mettreAJourPrevisualisation();
        chargerDonneesInitiales();
    }

    private void chargerDonneesInitiales() {
        Thread chargementThread = new Thread(() -> {
            try {
                donneesGlobales = ExtracteurDATA.chargerFichier("/Users/leamsi/Documents/Univ/L2/S4/GEN/TP/tp2gen/data/ValeursFoncieres-2024.csv");
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        chargementThread.start();
    }

    private void genererRapportHTML() {
        if (donneesGlobales == null || donneesGlobales.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Les données sont en cours de chargement.", "Veuillez patienter", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean isVille = radioVille.isSelected();
        String nomZone = txtLocalisationSaisie.getText().trim();
        if (nomZone.equals(placeholderActuel)) nomZone = "";

        String prixMin = txtPrixMin.getText().trim();
        String prixMax = txtPrixMax.getText().trim();
        String typeBien = (String) comboTypeBien.getSelectedItem();

        String surfaceMin = "0";
        int surfaceIndex = comboSurfaceHab.getSelectedIndex();
        if (surfaceIndex == 1) surfaceMin = "30";
        else if (surfaceIndex == 2) surfaceMin = "50";
        else if (surfaceIndex == 3) surfaceMin = "100";
        else if (surfaceIndex == 4) surfaceMin = "500";

        List<Transaction> transactionsFiltrees = MoteurFiltres.appliquerFiltres(
            donneesGlobales, isVille, nomZone, prixMin, prixMax, typeBien, surfaceMin
        );

        if (transactionsFiltrees.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aucun résultat trouvé.", "Vide", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        MoteurFiltres.trierTransactions(transactionsFiltrees, CritereTri.PRIX, true);

        String titreDuRapport = "Analyse DVF - " + (nomZone.isEmpty() ? "National" : nomZone);
        String metriqueChoisie = (String) comboStatistique.getSelectedItem();

        GenerateurHTML.genererEtOuvrirHTML(transactionsFiltrees, titreDuRapport, metriqueChoisie);
        forcerOuvertureNavigateur(new File("visualisation.html"));
    }

    private void forcerOuvertureNavigateur(File htmlFile) {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            if (os.contains("nix") || os.contains("nux") || os.contains("aix")) {
                Runtime.getRuntime().exec(new String[]{"firefox", htmlFile.getAbsolutePath()});
            } else {
                Desktop.getDesktop().browse(htmlFile.toURI());
            }
        } catch (Exception e) {
            System.err.println("Erreur ouverture navigateur : " + e.getMessage());
        }
    }

    private JPanel creerPanelCategorie(String titre) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(COLOR_PANEL_BG);
        TitledBorder border = BorderFactory.createTitledBorder(new LineBorder(COLOR_BORDER, 1), titre);
        border.setTitleFont(new Font("Segoe UI", Font.BOLD, 13));
        border.setTitleColor(COLOR_PRIMARY);
        panel.setBorder(BorderFactory.createCompoundBorder(border, new EmptyBorder(10, 10, 10, 10)));
        return panel;
    }

    private JLabel creerLabel(String texte) {
        JLabel label = new JLabel(texte);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return label;
    }

    private JRadioButton creerRadio(String texte, boolean selectionne) {
        JRadioButton radio = new JRadioButton(texte, selectionne);
        radio.setBackground(COLOR_PANEL_BG);
        return radio;
    }

    private JTextField creerTextField() {
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(Short.MAX_VALUE, 32));
        return field;
    }

    private JComboBox<String> creerComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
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
        radioVille.addActionListener(e -> updatePlaceholderText.run());
        radioDept.addActionListener(e -> updatePlaceholderText.run());
        radioRegion.addActionListener(e -> updatePlaceholderText.run());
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
            public void insertUpdate(DocumentEvent e) { mettreAJourPrevisualisation(); }
            public void removeUpdate(DocumentEvent e) { mettreAJourPrevisualisation(); }
            public void changedUpdate(DocumentEvent e) { mettreAJourPrevisualisation(); }
        };
        txtLocalisationSaisie.getDocument().addDocumentListener(docListener);
        comboStatistique.addActionListener(e -> mettreAJourPrevisualisation());
        comboTypeGraphique.addActionListener(e -> mettreAJourPrevisualisation());
    }

    private void mettreAJourPrevisualisation() {
        StringBuilder html = new StringBuilder("<html><body style='font-family: \"Segoe UI\", sans-serif; padding: 10px;'>");
        html.append("<h2 style='color: #0D47A1; margin-bottom: 5px;'>Aperçu des données</h2>");
        html.append("<table style='width: 100%; border-collapse: collapse; margin-top: 15px;'>");
        
        String indicateur = (String) comboStatistique.getSelectedItem();
        html.append("<tr><td style='padding: 6px 0; border-bottom: 1px solid #eee;'><b>Analyse</b></td>")
            .append("<td style='color: #1565C0;'>").append(indicateur).append("</td></tr>");
        html.append("</table></body></html>");
        labelResumeHtml.setText(html.toString());

        if (((String) comboTypeGraphique.getSelectedItem()).contains("Camembert")) {
            labelImageApercu.setIcon(new ImageIcon(creerImageCamembertDemo()));
        } else {
            labelImageApercu.setIcon(null);
        }
    }

    private BufferedImage creerImageCamembertDemo() {
        BufferedImage image = new BufferedImage(350, 350, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(new Color(30, 136, 229)); g2d.fillArc(50, 50, 250, 250, 0, 180);
        g2d.setColor(new Color(144, 202, 249)); g2d.fillArc(50, 50, 250, 250, 180, 100);
        g2d.setColor(new Color(21, 101, 192)); g2d.fillArc(50, 50, 250, 250, 280, 80);
        g2d.dispose();
        return image;
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        SwingUtilities.invokeLater(() -> new FenetrePrincipale().setVisible(true));
    }
}