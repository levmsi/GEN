package fr.univrennes.istic.l2gen.projet;

import java.util.ArrayList;
import java.util.List;

public class ExtracteurDVF {

    // Classe interne pour représenter une transaction immobilière
    public static class Transaction {
        String dateMutation;
        String natureMutation;
        String valeurFonciere;
        String commune;
        String typeLocal;
        String surfaceTerrain;

        @Override
        public String toString() {
            return String.format("Le %s : %s à %s (Valeur: %s €) - Type: %s, Terrain: %s m²",
                    dateMutation, natureMutation, commune, valeurFonciere, 
                    (typeLocal.isEmpty() ? "Non défini" : typeLocal), 
                    (surfaceTerrain.isEmpty() ? "0" : surfaceTerrain));
        }
    }

    public static void main(String[] args) {
        // Vos données brutes
        String donneesBrutes = """
                Identifiant de document|Reference document|1 Articles CGI|2 Articles CGI|3 Articles CGI|4 Articles CGI|5 Articles CGI|No disposition|Date mutation|Nature mutation|Valeur fonciere|No voie|B/T/Q|Type de voie|Code voie|Voie|Code postal|Commune|Code departement|Code commune|Prefixe de section|Section|No plan|No Volume|1er lot|Surface Carrez du 1er lot|2eme lot|Surface Carrez du 2eme lot|3eme lot|Surface Carrez du 3eme lot|4eme lot|Surface Carrez du 4eme lot|5eme lot|Surface Carrez du 5eme lot|Nombre de lots|Code type local|Type local|Identifiant local|Surface reelle bati|Nombre pieces principales|Nature culture|Nature culture speciale|Surface terrain
                |||||||000001|02/01/2024|Vente|346,50||||B020|LE DELIVRE|1230|CHALEY|01|76||B|514||||||||||||0||||||P||99
                |||||||000002|03/01/2024|Vente|10000,00||||B007|CHEVRY DESSOUS|1170|CHEVRY|01|103||B|1782||||||||||||0||||||S||115
                |||||||000001|08/01/2024|Vente|249000,00||||B086|PIN HAMEAU|1290|LAIZ|01|203||C|1065||||||||||||0||||||S||497
                |||||||000001|03/01/2024|Vente|329500,00|29||PL|0500|DU JURA|1170|GEX|01|173||AI|551||175||29||||||||2|2|Appartement||89|4|||
                |||||||000001|03/01/2024|Vente|329500,00|9001||PL|0500|DU JURA|1170|GEX|01|173||AI|551||50||||||||||1|3|Dépendance||0|0|||
                |||||||000001|09/01/2024|Vente|20000,00||||B579|AU CHAUME|1110|PLATEAU D'HAUTEVILLE|01|185|186|A|4||||||||||||0||||||BR||1584
                """;

        List<Transaction> transactions = new ArrayList<>();

        // 1. Découper le texte ligne par ligne
        String[] lignes = donneesBrutes.split("\n");

        // 2. Parcourir les lignes (en ignorant la première ligne d'en-tête)
        for (int i = 1; i < lignes.length; i++) {
            String ligne = lignes[i];
            
            // Si la ligne est vide, on l'ignore
            if (ligne.trim().isEmpty()) continue;

            // 3. Découper la ligne avec le séparateur "|"
            // Attention : "|" est un caractère spécial en regex, il faut l'échapper avec "\\|".
            // Le "-1" est crucial : il force Java à garder les colonnes vides à la fin de la ligne.
            String[] colonnes = ligne.split("\\|", -1);

            // 4. Extraire les données (en se basant sur les index des colonnes)
            // Index 8 = Date mutation, 10 = Valeur fonciere, 17 = Commune, etc.
            if (colonnes.length >= 43) {
                Transaction t = new Transaction();
                t.dateMutation = colonnes[8];
                t.natureMutation = colonnes[9];
                t.valeurFonciere = colonnes[10];
                t.commune = colonnes[17];
                t.typeLocal = colonnes[36];
                t.surfaceTerrain = colonnes[42];

                transactions.add(t);
            }
        }

        // 5. Afficher les résultats extraits
        System.out.println("--- DONNÉES EXTRAITES ---");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}