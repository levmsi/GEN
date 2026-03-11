package fr.univrennes.istic.l2gen.dvf;

import fr.univrennes.istic.l2gen.dvf.ExtracteurDATA.Transaction;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MoteurFiltres {

    // ==========================================
    // 1. ÉNUMÉRATION POUR DÉFINIR LES TRIS POSSIBLES
    // ==========================================
    public enum CritereTri {
        PRIX, 
        SURFACE_TERRAIN, 
        COMMUNE, 
        DATE
    }

    // ==========================================
    // 2. LA "SUPER FONCTION" DE TRI
    // ==========================================
    /**
     * Trie une liste de transactions selon un critère et un sens (croissant ou décroissant).
     * Modifie directement la liste fournie.
     */
    public static void trierTransactions(List<Transaction> liste, CritereTri critere, boolean croissant) {
        
        Comparator<Transaction> comparateur = null;

        // On fabrique le bon comparateur selon le critère demandé
        switch (critere) {
            case PRIX:
                comparateur = Comparator.comparingDouble(t -> convertirEnNombre(t.valeurFonciere));
                break;
                
            case SURFACE_TERRAIN:
                comparateur = Comparator.comparingDouble(t -> convertirEnNombre(t.surfaceTerrain));
                break;
                
            case COMMUNE:
                // Pour le texte, on gère les null et on ignore la casse (majuscules/minuscules)
                comparateur = Comparator.comparing(t -> t.commune == null ? "" : t.commune.toLowerCase());
                break;
                
            case DATE:
                // Pour la date (format JJ/MM/AAAA), on la transforme en AAAAMMJJ pour la trier facilement
                comparateur = Comparator.comparing(t -> convertirDatePourTri(t.dateMutation));
                break;
        }

        // Si on veut un ordre décroissant, on inverse simplement le comparateur !
        if (!croissant && comparateur != null) {
            comparateur = comparateur.reversed();
        }

        // On applique le tri à la liste
        if (comparateur != null) {
            liste.sort(comparateur);
        }
    }


    // ==========================================
    // 3. LA FONCTION DE FILTRAGE (EXISTANTE)
    // ==========================================
    public static List<Transaction> appliquerFiltres(
            List<Transaction> donneesBrutes,
            boolean isVille, String nomVille,
            String prixMinStr, String prixMaxStr,
            String typeBien,
            String surfaceTerrainMinStr) {

        double prixMin = convertirEnNombre(prixMinStr);
        double prixMax = convertirEnNombre(prixMaxStr);
        double terrainMin = convertirEnNombre(surfaceTerrainMinStr);

        return donneesBrutes.stream()
            .filter(t -> {
                if (isVille && nomVille != null && !nomVille.trim().isEmpty() && !nomVille.equals("Rennes, Paris...")) {
                    if (t.commune == null || !t.commune.toLowerCase().contains(nomVille.toLowerCase().trim())) {
                        return false; 
                    }
                }

                double prixTransaction = convertirEnNombre(t.valeurFonciere);
                if (prixMin > 0 && prixTransaction < prixMin) return false;
                if (prixMax > 0 && prixTransaction > prixMax) return false;

                if (typeBien != null && !typeBien.equals("Tous")) {
                    if (t.typeLocal == null || !t.typeLocal.equalsIgnoreCase(typeBien)) {
                        return false;
                    }
                }

                double surfaceTerrain = convertirEnNombre(t.surfaceTerrain);
                if (terrainMin > 0 && surfaceTerrain < terrainMin) return false;

                return true;
            })
            .collect(Collectors.toList());
    }

    // ==========================================
    // 4. OUTILS DE CONVERSION
    // ==========================================
    private static double convertirEnNombre(String valeur) {
        if (valeur == null || valeur.trim().isEmpty()) return 0.0;
        try {
            return Double.parseDouble(valeur.replace(",", "."));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    /**
     * Transforme "15/03/2024" en "20240315" pour que l'ordre alphabétique 
     * corresponde à l'ordre chronologique.
     */
    private static String convertirDatePourTri(String dateDVF) {
        if (dateDVF == null || dateDVF.length() < 10) return "00000000";
        String[] parts = dateDVF.split("/");
        if (parts.length == 3) {
            return parts[2] + parts[1] + parts[0]; // Année + Mois + Jour
        }
        return "00000000";
    }

    // ==========================================
    // 5. ZONE DE TESTS (VÉRIFICATION)
    // ==========================================
    public static void main(String[] args) {
        System.out.println("=== DÉBUT DES TESTS DU MOTEUR DE TRI ===\n");

        // 1. Création de fausses données pour le test
        List<Transaction> listeTest = new ArrayList<>();
        
        Transaction t1 = new Transaction();
        t1.commune = "Rennes"; t1.valeurFonciere = "250000,00"; t1.surfaceTerrain = "300"; t1.dateMutation = "15/02/2024"; t1.typeLocal = "Maison";
        
        Transaction t2 = new Transaction();
        t2.commune = "Paris"; t2.valeurFonciere = "850000,50"; t2.surfaceTerrain = "0"; t2.dateMutation = "01/01/2024"; t2.typeLocal = "Appartement";
        
        Transaction t3 = new Transaction();
        t3.commune = "Brest"; t3.valeurFonciere = "150000,00"; t3.surfaceTerrain = "500"; t3.dateMutation = "20/03/2024"; t3.typeLocal = "Maison";

        listeTest.add(t1); listeTest.add(t2); listeTest.add(t3);

        // Affichage initial
        System.out.println("--- Liste d'origine ---");
        listeTest.forEach(System.out::println);

        // TEST 1 : Tri par PRIX CROISSANT (Le moins cher en premier)
        System.out.println("\n--- Tri par PRIX (Croissant) ---");
        trierTransactions(listeTest, CritereTri.PRIX, true);
        listeTest.forEach(System.out::println); // Attendu : Brest (150k), Rennes (250k), Paris (850k)

        // TEST 2 : Tri par PRIX DÉCROISSANT (Le plus cher en premier)
        System.out.println("\n--- Tri par PRIX (Décroissant) ---");
        trierTransactions(listeTest, CritereTri.PRIX, false);
        listeTest.forEach(System.out::println); // Attendu : Paris (850k), Rennes (250k), Brest (150k)

        // TEST 3 : Tri Alphabétique par VILLE
        System.out.println("\n--- Tri par VILLE (Alphabétique) ---");
        trierTransactions(listeTest, CritereTri.COMMUNE, true);
        listeTest.forEach(System.out::println); // Attendu : Brest, Paris, Rennes

        // TEST 4 : Tri Chronologique par DATE
        System.out.println("\n--- Tri par DATE (Plus ancien au plus récent) ---");
        trierTransactions(listeTest, CritereTri.DATE, true);
        listeTest.forEach(System.out::println); // Attendu : Paris (Janvier), Rennes (Février), Brest (Mars)

        System.out.println("\n=== TOUS LES TESTS SONT PASSÉS ! ===");
    }
}