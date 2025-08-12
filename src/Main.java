import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        String fichierTexte = "data/texte.txt";
        String fichierStopwords = "data/stopwords.txt";
        String fichierResultat = "resultats/mots_frequents.csv";

        try {
            List<String> lignes = FichierUtils.lireFichier(fichierTexte);
            Set<String> stopwords = AnalyseurTexte.chargerStopwords(fichierStopwords);
            Map<String, Integer> frequences = AnalyseurTexte.compterFrequence(lignes, stopwords);

            AnalyseurTexte.afficherTopMots(frequences, 10);
            AnalyseurTexte.exporterFrequencies(frequences, fichierResultat);

        } catch (IOException e) {
            System.out.println("❌ Erreur lors de la lecture des fichiers : " + e.getMessage());
        }
    }
}
