package fr.univrennes.istic.l2gen.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class FenetrePrincipale extends JFrame {

    // --- Composants ---
    private JRadioButton radioVille, radioDept, radioRegion;
    private JTextField txtLocalisationSaisie;
    
    // Filtres financiers
    private JTextField txtPrixMin, txtPrixMax;
    // Filtres bâtiment
    private JComboBox<String> comboTypeBien;
    private JComboBox<String> comboSurfaceHab;
    // Filtres terrain
    private JTextField txtSurfaceTerrain;
    
    private JButton btnGenerer;
    private JLabel labelGraphique;
    private JComboBox<String> comboTypeGraphique;

    public FenetrePrincipale() {
        setTitle("DVF Visualiseur - V2 Esthétique");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Couleur de fond globale (un gris très clair façon site web)
        getContentPane().setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout(15, 15)); // Espacement entre les grandes zones

        // ==========================================
        // 1. ZONE CENTRALE : Affichage du graphique
        // ==========================================
        JPanel panneauCentre = new JPanel(new BorderLayout());
        panneauCentre.setBackground(Color.WHITE);
        // Ajout d'une ombre/bordure discrète
        panneauCentre.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(15, 15, 15, 0), // Marge extérieure (haut, gauche, bas, droite)
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1)
        ));

        labelGraphique = new JLabel("Le graphique apparaîtra ici", SwingConstants.CENTER);
        labelGraphique.setFont(new Font("Arial", Font.ITALIC, 16));
        labelGraphique.setForeground(Color.GRAY);
        panneauCentre.add(labelGraphique, BorderLayout.CENTER);
        
        add(panneauCentre, BorderLayout.CENTER);


        // ==========================================
        // 2. ZONE DE DROITE : Panneau latéral des Filtres
        // ==========================================
        // On crée un panneau principal pour la colonne de droite, avec un BoxLayout vertical
        JPanel panneauFiltres = new JPanel();
        panneauFiltres.setLayout(new BoxLayout(panneauFiltres, BoxLayout.Y_AXIS));
        panneauFiltres.setBackground(Color.WHITE);
        panneauFiltres.setBorder(new EmptyBorder(10, 10, 10, 10));

        // --- SECTION : Localisation ---
        JPanel panelLoc = creerPanelCategorie("Localisation");
        
        radioVille = new JRadioButton("Villes", true);
        radioDept = new JRadioButton("Dép.");
        radioRegion = new JRadioButton("Régions");
        radioVille.setBackground(Color.WHITE); radioDept.setBackground(Color.WHITE); radioRegion.setBackground(Color.WHITE);

        ButtonGroup grpLoc = new ButtonGroup();
        grpLoc.add(radioVille); grpLoc.add(radioDept); grpLoc.add(radioRegion);

        JPanel panelRadios = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelRadios.setBackground(Color.WHITE);
        panelRadios.add(radioVille); panelRadios.add(radioDept); panelRadios.add(radioRegion);
        panelLoc.add(panelRadios);

        // Champ de saisie dynamique
        txtLocalisationSaisie = new JTextField("Rennes, Paris...");
        txtLocalisationSaisie.setForeground(Color.GRAY); // Effet "placeholder"
        panelLoc.add(Box.createVerticalStrut(5)); // Petit espace
        panelLoc.add(txtLocalisationSaisie);
        
        panneauFiltres.add(panelLoc);
        panneauFiltres.add(Box.createVerticalStrut(15)); // Espace entre les catégories


        // --- SECTION : 1. Critères Financiers ---
        JPanel panelFinances = creerPanelCategorie("1. Critères Financiers");
        panelFinances.add(new JLabel("Prix Min (€):"));
        txtPrixMin = new JTextField();
        panelFinances.add(txtPrixMin);
        panelFinances.add(Box.createVerticalStrut(5));
        panelFinances.add(new JLabel("Prix Max (€):"));
        txtPrixMax = new JTextField();
        panelFinances.add(txtPrixMax);
        
        panneauFiltres.add(panelFinances);
        panneauFiltres.add(Box.createVerticalStrut(15));


        // --- SECTION : 2. Bâtiment ---
        JPanel panelBatiment = creerPanelCategorie("2. Bâtiment");
        panelBatiment.add(new JLabel("Type de bien :"));
        comboTypeBien = new JComboBox<>(new String[]{"Tous", "Appartement", "Maison", "Local", "Dépendance"});
        panelBatiment.add(comboTypeBien);
        panelBatiment.add(Box.createVerticalStrut(5));
        panelBatiment.add(new JLabel("Surface Habitable :"));
        comboSurfaceHab = new JComboBox<>(new String[]{"Peu importe", "< 30m²", "30-50m²", "50-80m²", "> 80m²"});
        panelBatiment.add(comboSurfaceHab);

        panneauFiltres.add(panelBatiment);
        panneauFiltres.add(Box.createVerticalStrut(15));


        // --- SECTION : 3. Terrain ---
        JPanel panelTerrain = creerPanelCategorie("3. Terrain");
        panelTerrain.add(new JLabel("Surface mini du terrain (m²) :"));
        txtSurfaceTerrain = new JTextField();
        panelTerrain.add(txtSurfaceTerrain);

        panneauFiltres.add(panelTerrain);
        panneauFiltres.add(Box.createVerticalStrut(15));

        // --- SECTION : Graphique & Bouton ---
        JPanel panelAction = new JPanel();
        panelAction.setLayout(new BoxLayout(panelAction, BoxLayout.Y_AXIS));
        panelAction.setBackground(Color.WHITE);
        
        panelAction.add(new JLabel("Type de vue :"));
        comboTypeGraphique = new JComboBox<>(new String[]{"Camembert", "Barres", "Colonnes"});
        comboTypeGraphique.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); // Pour qu'il prenne toute la largeur
        panelAction.add(comboTypeGraphique);
        panelAction.add(Box.createVerticalStrut(15));

        btnGenerer = new JButton("GÉNÉRER");
        btnGenerer.setFont(new Font("Arial", Font.BOLD, 14));
        btnGenerer.setBackground(new Color(41, 128, 185)); // Un beau bleu style "Bootstrap"
        btnGenerer.setForeground(Color.WHITE);
        btnGenerer.setFocusPainted(false); // Retire le cadre moche quand on clique
        // btnGenerer.setBorder(new EmptyBorder(10, 10, 10, 10)); // Optionnel : agrandir le bouton
        btnGenerer.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Clic sur le bouton
        btnGenerer.addActionListener(e -> actionGenererGraphique());

        panelAction.add(btnGenerer);
        panneauFiltres.add(panelAction);


        // ==========================================
        // SCROLL PANE : On met le panneau des filtres dans un ascenseur
        // ==========================================
        JScrollPane scrollPane = new JScrollPane(panneauFiltres);
        scrollPane.setPreferredSize(new Dimension(300, 0)); // Fixe la largeur de la colonne de droite
        scrollPane.setBorder(new EmptyBorder(15, 0, 15, 15)); // Marges
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER); // Pas de scroll horizontal
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Scroll plus fluide
        scrollPane.getViewport().setBackground(new Color(245, 245, 245)); // Fond raccord
        
        add(scrollPane, BorderLayout.EAST);
        
        // Ajout de la logique de grisage pour la localisation
        setupLocalisationLogic();
    }

    /**
     * Méthode utilitaire pour créer de jolies "boîtes" pour chaque catégorie
     */
    private JPanel creerPanelCategorie(String titre) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        
        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)), titre);
        border.setTitleFont(new Font("Arial", Font.BOLD, 12));
        border.setTitleColor(new Color(70, 70, 70));
        panel.setBorder(BorderFactory.createCompoundBorder(border, new EmptyBorder(5, 5, 5, 5)));
        
        return panel;
    }

    /**
     * Gère l'activation/désactivation du champ de texte selon le bouton radio
     */
    private void setupLocalisationLogic() {
        // Au clic sur un radio button, on vérifie lequel est sélectionné
        java.awt.event.ActionListener listener = e -> {
            if (radioVille.isSelected()) {
                txtLocalisationSaisie.setEnabled(true);
                // Si le texte est le placeholder, on le laisse, sinon on garde ce que l'utilisateur a tapé
            } else {
                txtLocalisationSaisie.setEnabled(false);
            }
        };

        radioVille.addActionListener(listener);
        radioDept.addActionListener(listener);
        radioRegion.addActionListener(listener);
    }

    /**
     * Action lors du clic sur le bouton Générer
     */
    private void actionGenererGraphique() {
        String loc = radioVille.isSelected() ? "Villes (" + txtLocalisationSaisie.getText() + ")" : 
                     (radioDept.isSelected() ? "Départements" : "Régions");
        String typeGraph = (String) comboTypeGraphique.getSelectedItem();
        
        System.out.println("--- DEMANDE DE GÉNÉRATION ---");
        System.out.println("Lieu : " + loc);
        System.out.println("Prix : " + txtPrixMin.getText() + " à " + txtPrixMax.getText());
        System.out.println("Type de bien : " + comboTypeBien.getSelectedItem());
        System.out.println("Graphique souhaité : " + typeGraph);
        
        labelGraphique.setForeground(Color.BLACK);
        labelGraphique.setText("<html><center>Génération du graphique <b>" + typeGraph + "</b><br>pour : " + loc + "</center></html>");
    }

    public static void main(String[] args) {
        // Look & Feel : essaie de donner le style du système d'exploitation plutôt que le vieux style Java Metal
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new FenetrePrincipale().setVisible(true);
        });
    }
}