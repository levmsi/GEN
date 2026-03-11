package fr.univrennes.istic.l2gen.visustats;

import fr.univrennes.istic.l2gen.geometrie.IForme;
import fr.univrennes.istic.l2gen.geometrie.Point;

/**
 * Interface pour la visualisation de données statistiques.
 * Étend IForme pour permettre la manipulation du graphique comme une forme
 * unique.
 */
public interface IDataVisualiseur extends IForme {

    /**
     * Ajoute une série de données au visualiseur.
     * * @param etiquette Le nom de la série (ex: "2024").
     * 
     * @param valeurs Les valeurs numériques associées.
     * @pre etiquette != null && valeurs.length > 0 [cite: 21]
     * @post le nombre de séries de données augmente de 1.
     * @return L'instance actuelle (API Fluente).
     */
    IDataVisualiseur ajouterDonnees(String etiquette, double... valeurs);

    /**
     * Définit les légendes des catégories (ex: "Ventes", "Pertes").
     * * @param legendes Liste des noms de catégories.
     * 
     * @pre legendes != null
     * @return L'instance actuelle.
     */
    IDataVisualiseur legender(String... legendes);

    /**
     * Calcule la disposition géométrique des formes en fonction des données.
     * Cette méthode doit être appelée avant enSVG().
     * * @pre Des données doivent avoir été ajoutées via ajouterDonnees.
     *
     * @post Les formes internes sont créées et positionnées.
     * @return L'instance actuelle.
     */
    IDataVisualiseur agencer();

    /**
     * Permet de configurer des options spécifiques au diagramme.
     * * @param options Chaînes de caractères de configuration.
     * 
     * @return L'instance actuelle.
     */
    IDataVisualiseur setOptions(String... options);
}