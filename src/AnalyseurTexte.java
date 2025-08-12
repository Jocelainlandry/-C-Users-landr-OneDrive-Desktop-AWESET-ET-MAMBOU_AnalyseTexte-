import java.io.*;
import java.nio.file.*;
import java.util.*;

public class AnalyseurTexte {

    public static Map<String, Integer> compterFrequence(List<String> lignes, Set<String> stopwords) {
        Map<String, Integer> frequences = new HashMap<>();
        for (String ligne : lignes) {
            String[] mots = ligne.toLowerCase().replaceAll("[^a-zàâéèêëîïôûùüç\s]", " ").split("\s+");
            for (String mot : mots) {
                if (!mot.isEmpty() && !stopwords.contains(mot)) {
                    frequences.put(mot, frequences.getOrDefault(mot, 0) + 1);
                }
            }
        }
        return frequences;
    }

    public static Set<String> chargerStopwords(String chemin) {
        Set<String> stopwords = new HashSet<>();
        try {
            List<String> lignes = Files.readAllLines(Paths.get(chemin));
            for (String mot : lignes) {
                stopwords.add(mot.trim().toLowerCase());
            }
        } catch (IOException e) {
            System.out.println("⚠️ Fichier stopwords non trouvé, aucun mot ne sera filtré.");
        }
        return stopwords;
    }

    public static void afficherTopMots(Map<String, Integer> frequences, int limite) {
        System.out.println("\nMots les plus fréquents :");
        frequences.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .limit(limite)
            .forEach(e -> System.out.println(e.getKey() + " : " + e.getValue()));
    }

    public static void exporterFrequencies(Map<String, Integer> frequences, String cheminFichier) {
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(Paths.get(cheminFichier)))) {
            pw.println("Mot,Frequence");
            frequences.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .forEach(e -> pw.println(e.getKey() + "," + e.getValue()));
            System.out.println("✅ Résultats exportés dans : " + cheminFichier);
        } catch (IOException e) {
            System.out.println("❌ Erreur lors de l'export des données.");
        }
    }
}
