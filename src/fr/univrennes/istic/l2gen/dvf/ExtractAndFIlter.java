package fr.univrennes.istic.l2gen.dvf;
import fr.univrennes.istic.l2gen.dvf.MoteurFiltres.CritereTri;
import java.util.List;

public class ExtractAndFIlter {




    public static void main(String args[]) {

        // on extrait toute la data
        List<ExtracteurDATA.Transaction> data = ExtracteurDATA.chargerFichier("ValeursFoncieres-2024.txt");
         // System.out.println(data.toString());

        // on filtre 
        MoteurFiltres.trierTransactions(data, CritereTri.PRIX, true);
        data.forEach(System.out::println); 
    }
    
}
