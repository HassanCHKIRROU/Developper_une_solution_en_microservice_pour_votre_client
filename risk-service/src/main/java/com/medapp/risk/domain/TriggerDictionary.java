package com.medapp.risk.domain;

import org.springframework.stereotype.Component;

import java.text.Normalizer;
import java.util.Collections;
import java.util.List;

/**
 * Dictionnaire des termes déclencheurs à rechercher dans les notes.
 *
 * - Les termes sont définis en français (avec accents) puis normalisés (sans accents, en minuscules).
 * - La recherche est insensible à la casse et aux accents.
 * - Le comptage additionne toutes les occurrences trouvées dans le texte fourni.
 *
 */
@Component
public class TriggerDictionary {

    /** Liste source (lisible) des termes déclencheurs. */
    private static final List<String> TRIGGERS = List.of(
            "Hémoglobine A1C",
            "Microalbumine",
            "Taille",
            "Poids",
            "Fumeur",
            "Fumeuse",
            "Anormal",
            "Cholestérol",
            "Vertiges",
            "Rechute",
            "Réaction",
            "Anticorps"
    );

    /** Liste normalisée (sans accents, minuscules) utilisée pour la recherche. */
    private final List<String> triggersNormalized =
            TRIGGERS.stream().map(TriggerDictionary::normalize).toList();
    

    /** Renvoie la liste lisible (non modifiable) des triggers. */
    public List<String> getReadableTriggers() {
        return Collections.unmodifiableList(TRIGGERS);
    }
    

    /** Renvoie la liste normalisée (non modifiable) des triggers. */
    public List<String> getNormalizedTriggers() {
        return Collections.unmodifiableList(triggersNormalized);
    }
    

    /**
     * Compte le nombre total d'occurrences des déclencheurs dans un unique texte.
     * @param text contenu libre (peut être null)
     */
    public int countInText(String text) {
        if (text == null || text.isBlank()) return 0;
        final String haystack = pad(normalize(text)); // texte normalisé + espaces sentinelles
        int total = 0;
        for (String needle : triggersNormalized) {
            total += countOccurrences(haystack, " " + needle + " ");
        }
        return total;
    }

    
    /**
     * Compte le nombre total d'occurrences des déclencheurs à travers plusieurs textes.
     * @param texts liste de contenus (peut contenir des null)
     */
    public int countInTexts(List<String> texts) {
        if (texts == null || texts.isEmpty()) return 0;
        int sum = 0;
        for (String t : texts) {
            sum += countInText(t);
        }
        return sum;
    }

    // ----------- Helpers de normalisation / comptage -----------

    /** Supprime accents, met en minuscules et remplace toute séquence non alphanumérique par un espace. */
    private static String normalize(String input) {
        if (input == null) return "";
        String n = Normalizer.normalize(input, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "")            // enlève les diacritiques
                .toLowerCase()
                .replace('’', '\'');                  // quote typographique -> simple quote
        // Tout ce qui n'est pas [a-z0-9] devient un espace unique
        n = n.replaceAll("[^a-z0-9]+", " ").trim();
        return n;
    }

    
    /** Ajoute un espace de garde au début et à la fin pour simuler des "bornes de mots". */
    private static String pad(String s) {
        return " " + s + " ";
    }
    

    /** Compte les occurrences (non chevauchantes) de 'needle' dans 'haystack'. */
    private static int countOccurrences(String haystack, String needle) {
        int count = 0;
        int idx = haystack.indexOf(needle);
        while (idx != -1) {
            count++;
            idx = haystack.indexOf(needle, idx + needle.length());
        }
        return count;
    }
}
