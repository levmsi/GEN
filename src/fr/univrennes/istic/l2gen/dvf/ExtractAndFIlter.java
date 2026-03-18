package fr.univrennes.istic.l2gen.dvf;
import fr.univrennes.istic.l2gen.dvf.MoteurFiltres.CritereTri;
import src.fr.univrennes.istic.l2gen.dvf.ExtracteurDATA.Transaction;

import java.util.List;

public class ExtractAndFIlter {




    public static void main(String args[]) {

        // on extrait toute la data
        List<ExtracteurDATA.Transaction> data = ExtracteurDATA.chargerFichier("ValeursFoncieres-2024.txt");
         // System.out.println(data.toString());

        // on filtre 
        MoteurFiltres.trierTransactions(data, CritereTri.PRIX, true);
        data.forEach(System.out::println); 
        System.out.println();
           // On utilise appliquerFiltres en lui demandant spécifiquement des "Maison"
        List<ExtracteurDATA.Transaction> listeFiltree = MoteurFiltres.appliquerFiltres(
            data, 
            false, null,   // On ne filtre pas par ville
            "0", "0",      // Pas de limite de prix min/max
            "Maison",      // C'est ici qu'on masque tout ce qui n'est pas une "Maison" !
            "0"            // Pas de limite de surface de terrain
        );
        listeFiltree.forEach(System.out::println); 
    }
    
}
