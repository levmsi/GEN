package fr.univrennes.istic.l2gen.ui;

import fr.univrennes.istic.l2gen.dvf.ExtracteurDATA;
import fr.univrennes.istic.l2gen.dvf.ExtracteurDATA.Transaction;
import fr.univrennes.istic.l2gen.dvf.MoteurFiltres;
import fr.univrennes.istic.l2gen.dvf.MoteurFiltres.CritereTri;

import fr.univrennes.istic.l2gen.geometrie.IForme;
import fr.univrennes.istic.l2gen.geometrie.Point;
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
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
    private JComboBox<String> comboTypeBien, comboSurfaceHab, comboTypeGraphique;
    private JLabel labelResumeHtml;
    // Le panneau qui dessine le vrai graphique Swing
    private PanneauGraphique panneauGraphique;

    // --- Données globales ---
    private List<Transaction> donneesGlobales = new ArrayList<>();
    private List<Transaction> transactionsFiltrees = new ArrayList<>();

    public FenetrePrincipale() {
        setTitle("DVF Analytics Pro - 2024");
        setSize(1280, 800);
        setMinimumSize(new Dimension(800, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(COLOR_BG_APP);
        setLayout(new BorderLayout(0, 0));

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

        // 2. ZONE CENTRALE (Aperçu Graphique)
        JPanel panneauCentreWrapper = new JPanel(new BorderLayout());
        panneauCentreWrapper.setBackground(COLOR_BG_APP);
        panneauCentreWrapper.setBorder(new EmptyBorder(20, 20, 20, 10));
        JPanel panneauCentre = new JPanel(new BorderLayout());
        panneauCentre.setBackground(COLOR_PANEL_BG);
        panneauCentre.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COLOR_BORDER, 1, true), new EmptyBorder(20, 20, 20, 20)));
        labelResumeHtml = new JLabel();
        labelResumeHtml.setVerticalAlignment(SwingConstants.TOP);
        panneauCentre.add(labelResumeHtml, BorderLayout.NORTH);
        panneauGraphique = new PanneauGraphique();
        panneauCentre.add(panneauGraphique, BorderLayout.CENTER);
        panneauCentreWrapper.add(panneauCentre, BorderLayout.CENTER);

        // 3. PANNEAU LATÉRAL (Filtres)
        JPanel panneauFiltres = new JPanel();
        panneauFiltres.setLayout(new BoxLayout(panneauFiltres, BoxLayout.Y_AXIS));
        panneauFiltres.setBackground(COLOR_PANEL_BG);
        panneauFiltres.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Localisation
        JPanel panelLoc = creerPanelCategorie("📍 Échelle d'Analyse");
        radioVille = creerRadio("Villes", true);
        radioDept = creerRadio("Dép.", false);
        radioRegion = creerRadio("Régions", false);
        ButtonGroup grpLoc = new ButtonGroup();
        grpLoc.add(radioVille);
        grpLoc.add(radioDept);
        grpLoc.add(radioRegion);
        JPanel panelRadios = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelRadios.setBackground(COLOR_PANEL_BG);
        panelRadios.add(radioVille);
        panelRadios.add(radioDept);
        panelRadios.add(radioRegion);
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
        comboTypeBien = creerComboBox(
                new String[] { "Tous les types", "Appartement", "Maison", "Local Industriel", "Dépendance" });
        panelBatiment.add(comboTypeBien);
        panelBatiment.add(Box.createVerticalStrut(10));
        panelBatiment.add(creerLabel("Surface de Terrain Minimum :"));
        comboSurfaceHab = creerComboBox(new String[] { "Toutes surfaces", "> 30m²", "> 50m²", "> 100m²", "> 500m²" });
        panelBatiment.add(comboSurfaceHab);
        panneauFiltres.add(panelBatiment);
        panneauFiltres.add(Box.createVerticalStrut(15));

        // Analyse
        JPanel panelAnalyse = creerPanelCategorie("📊 Paramètres du Graphique");
        panelAnalyse.add(creerLabel("Type de graphique :"));
        comboTypeGraphique = creerComboBox(
                new String[] { "Camembert", "Diagramme en Barres", "Diagramme en Colonnes" });
        panelAnalyse.add(comboTypeGraphique);
        panneauFiltres.add(panelAnalyse);
        panneauFiltres.add(Box.createVerticalStrut(25));

        // Bouton d'action pour exporter
        JButton btnGenerer = new JButton("EXPORTER EN HTML");
        btnGenerer.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnGenerer.setBackground(COLOR_BUTTON_BG);
        btnGenerer.setForeground(Color.BLACK);
        btnGenerer.setFocusPainted(false);
        btnGenerer.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnGenerer.setBorder(new EmptyBorder(12, 10, 12, 10));
        btnGenerer.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnGenerer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        panneauFiltres.add(btnGenerer);
        btnGenerer.addActionListener(e -> genererRapportHTML());

        panneauFiltres.add(Box.createVerticalGlue());

        // ScrollPane
        JScrollPane scrollPane = new JScrollPane(panneauFiltres);
        scrollPane.setMinimumSize(new Dimension(300, 0));
        scrollPane.setBorder(new LineBorder(COLOR_BORDER, 1, true));
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        JPanel panelDroitWrapper = new JPanel(new BorderLayout());
        panelDroitWrapper.setBackground(COLOR_BG_APP);
        panelDroitWrapper.setBorder(new EmptyBorder(20, 10, 20, 20));
        panelDroitWrapper.add(scrollPane, BorderLayout.CENTER);

        // 4. LE SÉPARATEUR COULISSANT
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panneauCentreWrapper, panelDroitWrapper);
        splitPane.setContinuousLayout(true);
        splitPane.setResizeWeight(0.75);
        splitPane.setBorder(null);
        add(splitPane, BorderLayout.CENTER);

        setupPlaceholderLogic();
        setupLiveUpdateListeners();

        chargerDonneesInitiales();
    }

    // ==========================================
    // LOGIQUE DE MISE A JOUR DES DONNÉES
    // ==========================================

    private void chargerDonneesInitiales() {
        Thread chargementThread = new Thread(() -> {
            try {
                donneesGlobales = ExtracteurDATA.chargerFichier("ValeursFoncieres-2024.txt");
                if (donneesGlobales.isEmpty()) {
                    SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(FenetrePrincipale.this,
                            "Le fichier de données est introuvable ou vide.", "Alerte", JOptionPane.WARNING_MESSAGE));
                } else {
                    SwingUtilities.invokeLater(this::mettreAJourDonnees);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        chargementThread.start();
    }

    private void mettreAJourDonnees() {
        if (donneesGlobales == null || donneesGlobales.isEmpty())
            return;

        boolean isVille = radioVille.isSelected();
        String nomZone = txtLocalisationSaisie.getText().trim();
        if (nomZone.equals(placeholderActuel))
            nomZone = "";

        String prixMin = txtPrixMin.getText().trim();
        String prixMax = txtPrixMax.getText().trim();

        String typeBien = (String) comboTypeBien.getSelectedItem();
        if (comboTypeBien.getSelectedIndex() == 0)
            typeBien = "Tous";

        String surfaceMin = "0";
        int surfaceIndex = comboSurfaceHab.getSelectedIndex();
        if (surfaceIndex == 1)
            surfaceMin = "30";
        else if (surfaceIndex == 2)
            surfaceMin = "50";
        else if (surfaceIndex == 3)
            surfaceMin = "100";
        else if (surfaceIndex == 4)
            surfaceMin = "500";

        transactionsFiltrees = MoteurFiltres.appliquerFiltres(
                donneesGlobales, isVille, nomZone, prixMin, prixMax, typeBien, surfaceMin);
        MoteurFiltres.trierTransactions(transactionsFiltrees, CritereTri.PRIX, true);

        mettreAJourTextesUI();

        IDataVisualiseur nouveauDiagramme = preparerDiagramme();
        panneauGraphique.setDiagramme(nouveauDiagramme);
    }

    private IDataVisualiseur preparerDiagramme() {
        if (transactionsFiltrees.isEmpty())
            return null;

        String choixGraphique = (String) comboTypeGraphique.getSelectedItem();
        IDataVisualiseur diag = null;

        Map<String, Long> repartition = transactionsFiltrees.stream()
                .collect(Collectors.groupingBy(
                        t -> (t.typeLocal == null || t.typeLocal.trim().isEmpty()) ? "Inconnu" : t.typeLocal,
                        Collectors.counting()));

        String[] legendes = repartition.keySet().toArray(new String[0]);
        double[] valeurs = new double[repartition.size()];
        int idx = 0;
        for (Long count : repartition.values())
            valeurs[idx++] = count.doubleValue();

        String[] palette = { "blue", "green", "red", "yellow", "brown", "orange", "purple" };

        if ("Camembert".equals(choixGraphique)) {
            diag = new DiagCamemberts("Répartition par Type");
            diag.ajouterDonnees("Biens", valeurs);
            diag.legender(legendes);
            diag.agencer(); // Le Camembert crée ses secteurs pendant l'agencement
            diag.colorier(palette); // Il FAUT le colorier APRÈS !
        } else if ("Diagramme en Barres".equals(choixGraphique)) {
            diag = new DiagBarres("Volumes de Ventes par Type");
            diag.ajouterDonnees("Total Ventes", valeurs);
            diag.legender(legendes);
            diag.colorier(palette); // DiagBarres sauvegarde la palette AVANT
            diag.agencer();
        } else if ("Diagramme en Colonnes".equals(choixGraphique)) {
            diag = new DiagColonnes("Volumes de Ventes par Type");
            diag.ajouterDonnees("Total Ventes", valeurs);
            diag.legender(legendes);
            diag.agencer();
        }

        return diag;
    }

    // ==========================================
    // EXPORT HTML
    // ==========================================
    private void genererRapportHTML() {
        if (transactionsFiltrees.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aucune donnée à exporter avec ces filtres.", "Vide",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String zone = txtLocalisationSaisie.getText().trim();
        String titre = "Analyse DVF - " + (zone.isEmpty() || zone.equals(placeholderActuel) ? "National" : zone);
        // CORRECTION DE L'ERREUR DE COMPILATION ICI
        // On passe le 3ème argument requis par la méthode de GenerateurHTML
        String metrique = "Répartition par Type de Bien";
        GenerateurHTML.genererEtOuvrirHTML(transactionsFiltrees, titre, metrique);
        forcerOuvertureNavigateur(new File("visualisation.html"));
    }

    private void forcerOuvertureNavigateur(File htmlFile) {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            if (os.contains("nix") || os.contains("nux") || os.contains("aix")) {
                Runtime.getRuntime().exec(new String[] { "xdg-open", htmlFile.getAbsolutePath() });
            } else {
                Desktop.getDesktop().browse(htmlFile.toURI());
            }
        } catch (Exception e) {
            System.err.println("Erreur ouverture navigateur : " + e.getMessage());
        }
    }

    // ==========================================
    // LE MOTEUR DE RENDU REFLECTION
    // ==========================================
    class PanneauGraphique extends JPanel {
        private IDataVisualiseur diagrammeActuel;

        public void setDiagramme(IDataVisualiseur diag) {
            this.diagrammeActuel = diag;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (diagrammeActuel == null) {
                dessinerMessageVide(g);
                return;
            }

            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            double originalWidth = 800.0;
            double originalHeight = 600.0;
            double scaleX = getWidth() / originalWidth;
            double scaleY = getHeight() / originalHeight;
            double scale = Math.min(scaleX, scaleY);
            double offsetX = (getWidth() - (originalWidth * scale)) / 2;
            double offsetY = (getHeight() - (originalHeight * scale)) / 2;
            g2d.translate(offsetX, offsetY);
            g2d.scale(scale, scale);

            dessinerFormes(g2d, diagrammeActuel);
        }

        private void dessinerMessageVide(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.setFont(new Font("Segoe UI", Font.ITALIC, 16));
            String msg = "Aucun résultat pour ces filtres ou chargement en cours...";
            FontMetrics fm = g2d.getFontMetrics();
            g2d.drawString(msg, (getWidth() - fm.stringWidth(msg)) / 2, getHeight() / 2);
        }

        @SuppressWarnings("unchecked")
        private void dessinerFormes(Graphics2D g2d, IForme forme) {
            if (forme == null)
                return;
            String nomClasse = forme.getClass().getSimpleName();
            Point centre = forme.centre();
            try {
                if (nomClasse.equals("Groupe") || nomClasse.equals("DiagBarres") || nomClasse.equals("DiagColonnes")
                        || nomClasse.equals("DiagCamemberts") || nomClasse.equals("Camembert")) {
                    List<?> enfants = getValeurChampPrive(forme, "formes", null);
                    if (enfants == null)
                        enfants = getValeurChampPrive(forme, "secteurs", null);
                    if (enfants != null) {
                        for (Object enfant : enfants) {
                            if (enfant instanceof IForme) {
                                dessinerFormes(g2d, (IForme) enfant);
                            }
                        }
                    }
                } else if (nomClasse.equals("Rectangle")) {
                    double l = forme.largeur();
                    double h = forme.hauteur();
                    String couleur = getValeurChampPrive(forme, "couleur", "black");
                    g2d.setColor(traduireCouleur(couleur));
                    g2d.fillRect((int) (centre.x() - l / 2), (int) (centre.y() - h / 2), (int) l, (int) h);
                } else if (nomClasse.equals("Texte")) {
                    String texte = getValeurChampPrive(forme, "texte", "");
                    String couleur = getValeurChampPrive(forme, "couleur", "black");
                    g2d.setColor(traduireCouleur(couleur));
                    g2d.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                    g2d.drawString(texte, (int) centre.x() - (g2d.getFontMetrics().stringWidth(texte) / 2),
                            (int) centre.y());
                } else if (nomClasse.equals("Ligne")) {
                    List<Point> sommets = (List<Point>) forme.getClass().getMethod("getSommets").invoke(forme);
                    String couleur = getValeurChampPrive(forme, "couleur", "black");
                    g2d.setColor(traduireCouleur(couleur));
                    for (int i = 0; i < sommets.size() - 1; i++) {
                        Point p1 = sommets.get(i);
                        Point p2 = sommets.get(i + 1);
                        g2d.drawLine((int) p1.x(), (int) p1.y(), (int) p2.x(), (int) p2.y());
                    }
                } else if (nomClasse.equals("Secteur")) {
                    double rayon = forme.largeur() / 2;
                    double angle = (double) forme.getClass().getMethod("getAngle").invoke(forme);
                    double arc = (double) forme.getClass().getMethod("getArc").invoke(forme);
                    String couleur = (String) forme.getClass().getMethod("getCouleur").invoke(forme);
                    g2d.setColor(traduireCouleur(couleur));
                    g2d.fillArc((int) (centre.x() - rayon), (int) (centre.y() - rayon), (int) (rayon * 2),
                            (int) (rayon * 2), (int) -angle, (int) -arc);
                }
            } catch (Exception e) {
            }
        }

        private Color traduireCouleur(String nom) {
            if (nom == null)
                return Color.BLACK;
            switch (nom.toLowerCase()) {
                case "red":
                    return new Color(231, 76, 60);
                case "blue":
                    return new Color(52, 152, 219);
                case "green":
                    return new Color(46, 204, 113);
                case "yellow":
                    return new Color(241, 196, 15);
                case "brown":
                    return new Color(139, 69, 19);
                case "orange":
                    return new Color(230, 126, 34);
                case "purple":
                    return new Color(155, 89, 182);
                case "white":
                    return Color.WHITE;
                default:
                    if (nom.startsWith("#")) {
                        try {
                            return Color.decode(nom);
                        } catch (Exception e) {
                        }
                    }
                    return Color.DARK_GRAY;
            }
        }

        @SuppressWarnings("unchecked")
        private <T> T getValeurChampPrive(Object obj, String nomChamp, T valeurDefaut) {
            Class<?> c = obj.getClass();
            while (c != null) {
                try {
                    java.lang.reflect.Field field = c.getDeclaredField(nomChamp);
                    field.setAccessible(true);
                    return (T) field.get(obj);
                } catch (Exception e) {
                    c = c.getSuperclass();
                }
            }
            return valeurDefaut;
        }
    }

    // ==========================================
    // UI UTILITAIRES ET ECOUTEURS
    // ==========================================

    private void mettreAJourTextesUI() {
        StringBuilder html = new StringBuilder(
                "<html><body style='font-family: \"Segoe UI\", sans-serif; padding: 5px; color: #333;'>");
        html.append("<h3 style='color: #0D47A1; margin-bottom: 5px; margin-top:0;'>État de l'analyse</h3>");
        html.append("<span style='font-size: 11px; color:#555;'>Transactions trouvées : <b>")
                .append(transactionsFiltrees.size()).append("</b></span><br/>");

        // --- GESTION DES FILTRES ACTIFS VISUELS ---
        List<String> filtresActifs = new ArrayList<>();

        String loc = txtLocalisationSaisie.getText().trim();
        if (!loc.isEmpty() && !loc.equals(placeholderActuel)) {
            String echelle = radioVille.isSelected() ? "Ville" : (radioDept.isSelected() ? "Dép." : "Région");
            filtresActifs.add("📍 " + echelle + " : " + loc);
        }

        String pMin = txtPrixMin.getText().trim();
        String pMax = txtPrixMax.getText().trim();
        if (!pMin.isEmpty() || !pMax.isEmpty()) {
            filtresActifs.add("💶 " + (pMin.isEmpty() ? "0" : pMin) + " à " + (pMax.isEmpty() ? "Max" : pMax) + " €");
        }

        if (comboTypeBien.getSelectedIndex() > 0) {
            filtresActifs.add("🏠 " + comboTypeBien.getSelectedItem());
        }

        if (comboSurfaceHab.getSelectedIndex() > 0) {
            filtresActifs.add("📏 " + comboSurfaceHab.getSelectedItem());
        }

        if (!filtresActifs.isEmpty()) {
            html.append("<div style='margin-top: 10px; font-size: 11px;'>");
            for (String f : filtresActifs) {
                html.append(
                        "<span style='background-color: #E3F2FD; color: #0D47A1; padding: 4px 8px; border-radius: 4px; margin-right: 5px; display: inline-block; margin-bottom: 5px;'>")
                        .append(f).append("</span> ");
            }
            html.append("</div>");
        }

        html.append("</body></html>");
        labelResumeHtml.setText(html.toString());
    }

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
        field.setBorder(BorderFactory.createCompoundBorder(new LineBorder(new Color(200, 200, 200), 1),
                new EmptyBorder(6, 8, 6, 8)));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        return field;
    }

    private JComboBox<String> creerComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        return combo;
    }

    private void setupPlaceholderLogic() {
        Runnable updatePlaceholderText = () -> {
            if (radioVille.isSelected())
                placeholderActuel = "Ex: Rennes, Paris, Lyon...";
            else if (radioDept.isSelected())
                placeholderActuel = "Ex: 35, Morbihan, 75...";
            else if (radioRegion.isSelected())
                placeholderActuel = "Ex: Bretagne, Ile-de-France...";
            txtLocalisationSaisie.setForeground(COLOR_TEXT_MUTED);
            txtLocalisationSaisie.setText(placeholderActuel);
            mettreAJourDonnees();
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
            public void insertUpdate(DocumentEvent e) {
                mettreAJourDonnees();
            }

            public void removeUpdate(DocumentEvent e) {
                mettreAJourDonnees();
            }

            public void changedUpdate(DocumentEvent e) {
                mettreAJourDonnees();
            }
        };
        txtLocalisationSaisie.getDocument().addDocumentListener(docListener);
        txtPrixMin.getDocument().addDocumentListener(docListener);
        txtPrixMax.getDocument().addDocumentListener(docListener);
        ActionListener comboListener = e -> mettreAJourDonnees();
        comboTypeBien.addActionListener(comboListener);
        comboSurfaceHab.addActionListener(comboListener);
        comboTypeGraphique.addActionListener(comboListener);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }
        SwingUtilities.invokeLater(() -> new FenetrePrincipale().setVisible(true));
    }
}
