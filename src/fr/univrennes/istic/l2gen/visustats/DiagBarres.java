package fr.univrennes.istic.l2gen.visustats;

import fr.univrennes.istic.l2gen.geometrie.*;
import java.util.ArrayList;
import java.util.List;

public class DiagBarres extends Groupe implements IDataVisualiseur {
   // private String titre;
    // On stocke les étiquettes (ex: "2010") pour les afficher à gauche
    private List<String> etiquettes = new ArrayList<>();
    private List<double[]> series = new ArrayList<>();
    private String[] legendesCategories;
    // Couleurs officielles du TP
    private String[] tabCouleurs = {
            "blue", // Afrique
            "green", // Amérique
            "red", // Asie
            "yellow", // Europe
            "brown" // Océanie
    };

    public DiagBarres(String titre) {
        super();
        this.titre = titre;
    }

    @Override
    public IDataVisualiseur ajouterDonnees(String etiquette, double... valeurs) {
        this.etiquettes.add(etiquette);
        this.series.add(valeurs);
        return this;
    }

    @Override
    public IDataVisualiseur legender(String... legendes) {
        this.legendesCategories = legendes;
        return this;
    }

    @Override
    public IForme colorier(String... couleurs) {
        this.tabCouleurs = couleurs;
        return this;
    }

    @Override
    public IDataVisualiseur agencer() {
        this.vider();
        if (series.isEmpty())
            return this;
        // ajout du titre
        this.ajouter(new Texte(350, 30, 18, "Emissions de CO2 (en Mt)"));

        // --- CONFIGURATION ---
        double xAxeY = 100.0;
        double ySol = 450.0;
        double hMaxGraph = 350.0;
        double largeurBarre = 180.0;
        double espaceEntreGroupes = 40.0;
        double maxEchelle = 30130.0;

        // 1. GRADUATIONS AXE Y
        double[] graduationsY = { 6026, 12052, 18078, 24104, 30130 };
        for (double val : graduationsY) {
            double yGrad = ySol - (val / maxEchelle) * hMaxGraph;
            this.ajouter(new Ligne(xAxeY - 5, yGrad, xAxeY, yGrad));
            this.ajouter(new Texte(xAxeY - 45, yGrad + 5, 12, String.valueOf((int) val)));
        }

        // 2. COLONNES EMPILLÉES
        double xCourant = xAxeY + 1;

        for (int j = 0; j < series.size(); j++) {
            double[] donnees = series.get(j);
            double yNiveauActuel = ySol;

            for (int i = 0; i < donnees.length; i++) {
                double h = (donnees[i] / maxEchelle) * hMaxGraph;
                if (h <= 0)
                    continue;

                double xCentre = xCourant + (largeurBarre / 2.0);
                double yCentre = yNiveauActuel - (h / 2.0);

                Rectangle segment = new Rectangle(xCentre, yCentre, largeurBarre, h);
                // Utilise les couleurs définies par colorier()
                segment.colorier(tabCouleurs[i % tabCouleurs.length]);
                this.ajouter(segment);

                yNiveauActuel -= h;
            }

            if (j < etiquettes.size()) {
                this.ajouter(new Texte(xCourant + (largeurBarre / 2.0), ySol + 30, 14, etiquettes.get(j)));
            }
            xCourant += largeurBarre + espaceEntreGroupes;
        }

        // 3. AXES
        this.ajouter(new Ligne(xAxeY, ySol, xCourant - espaceEntreGroupes, ySol));
        this.ajouter(new Ligne(xAxeY, ySol, xAxeY, ySol - hMaxGraph - 20));

        // 4. DESSIN DE LA LÉGENDE DYNAMIQUE
        // On vérifie si legender() a été appelé
        if (legendesCategories != null) {
            double xLegende = xAxeY;
            double yLegende = ySol + 65; // Un peu plus d'espace
            double tailleCarre = 15.0;

            for (int i = 0; i < legendesCategories.length; i++) {
                // Petit carré de couleur
                Rectangle r = new Rectangle(xLegende + (tailleCarre / 2), yLegende, tailleCarre, tailleCarre);
                r.colorier(tabCouleurs[i % tabCouleurs.length]);
                this.ajouter(r);

                // Nom de la catégorie à côté
                // Le décalage "xLegende + 50" dépend de la taille de votre police
                this.ajouter(new Texte(xLegende + 55, yLegende + 5, 12, legendesCategories[i]));

                // Décalage pour le prochain élément
                xLegende += 125;

                // Si on dépasse la largeur, on passe à la ligne
                if (xLegende > 700) {
                    xLegende = xAxeY;
                    yLegende += 25;
                }
            }
        }

        return this;
    }

    // private void nettoyer() {
    //     try {
    //         java.lang.reflect.Field field = Groupe.class.getDeclaredField("formes");
    //         field.setAccessible(true);
    //         ((List<?>) field.get(this)).clear();
    //     } catch (Exception e) {
    //     }
    // }

    @Override
    public IDataVisualiseur setOptions(String... options) {
        return this;
    }
}