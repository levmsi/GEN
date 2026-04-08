package fr.univrennes.istic.l2gen.dvf;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;
import fr.univrennes.istic.l2gen.dvf.ExtracteurDATA.Transaction;

public class MoteurFiltresTest {

    @Test
    public void testFiltrageEtTriMaison() {
        // 1. PRÉPARATION DES DONNÉES
        List<Transaction> listeTest = new ArrayList<>();

        Transaction t1 = new Transaction();
        t1.commune = "Rennes";
        t1.valeurFonciere = "250000,00";
        t1.surfaceTerrain = "300";
        t1.dateMutation = "15/02/2024";
        t1.typeLocal = "Maison";

        Transaction t2 = new Transaction();
        t2.commune = "Paris";
        t2.valeurFonciere = "850000,50";
        t2.surfaceTerrain = "0";
        t2.dateMutation = "01/01/2024";
        t2.typeLocal = "Appartement";

        Transaction t3 = new Transaction();
        t3.commune = "Brest";
        t3.valeurFonciere = "150000,00";
        t3.surfaceTerrain = "500";
        t3.dateMutation = "20/03/2024";
        t3.typeLocal = "Maison";

        listeTest.add(t1);
        listeTest.add(t2);
        listeTest.add(t3);

        // 2. EXÉCUTION DU FILTRAGE (On garde uniquement les Maisons)
        List<Transaction> listeFiltree = MoteurFiltres.appliquerFiltres(
                listeTest,
                false, null,
                "0", "0",
                "Maison",
                "0");

        // Vérification automatique du filtrage
        assertEquals("Il devrait rester exactement 2 maisons", 2, listeFiltree.size());
        assertEquals("Maison", listeFiltree.get(0).typeLocal);
        assertEquals("Maison", listeFiltree.get(1).typeLocal);

        // 3. EXÉCUTION DU TRI (par PRIX Croissant)
        MoteurFiltres.trierTransactions(listeFiltree, MoteurFiltres.CritereTri.PRIX, true);

        // Vérification automatique du tri (150 000 < 250 000)
        assertEquals("Brest devrait être en premier car moins cher", "Brest", listeFiltree.get(0).commune);
        assertEquals("Rennes devrait être en second", "Rennes", listeFiltree.get(1).commune);
    }
}