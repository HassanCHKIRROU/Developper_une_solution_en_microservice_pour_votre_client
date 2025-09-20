package com.medapp.risk.util;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Utilitaires de normalisation de texte (sans dépendance externe).
 *
 * Objectifs :
 *  - Mettre en minuscules
 *  - Supprimer les accents/diacritiques (é -> e, ç -> c, …)
 *  - Normaliser quelques ligatures et apostrophes (œ -> oe, ’ -> ')
 *  - Remplacer toute ponctuation par des espaces
 *  - Compacter les espaces
 *
 */
public final class TextNormalizer {

    // Regex précompilées pour de bonnes perfs
    private static final Pattern COMBINING_MARKS = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
    private static final Pattern NON_ALNUM = Pattern.compile("[^a-z0-9]+");
    private static final Pattern MULTI_SPACE = Pattern.compile("\\s+");

    private TextNormalizer() { /* util class */ }

    /**
     * Normalise une chaîne pour la comparaison plein-texte.
     * @param input texte brut (peut être null)
     * @return texte normalisé (jamais null ; string vide si input vide/null)
     */
    public static String normalize(String input) {
        if (input == null || input.isBlank()) {
            return "";
        }

        // Harmonise les apostrophes courbes et tirets exotiques avant la décomposition
        String s = input
                .replace('’', '\'')
                .replace('`', '\'')
                .replace('‘', '\'')
                .replace('–', '-')  // en-dash
                .replace('—', '-')  // em-dash
                .replace('‒', '-')  // figure dash
                .replace('„', '"')
                .replace('“', '"')
                .replace('”', '"');

        // Décomposition Unicode + suppression des diacritiques
        s = Normalizer.normalize(s, Normalizer.Form.NFD);
        s = COMBINING_MARKS.matcher(s).replaceAll("");

        // Ligatures et cas particuliers fréquents en FR
        s = s
                .replace("œ", "oe")
                .replace("Œ", "oe")
                .replace("æ", "ae")
                .replace("Æ", "ae")
                .replace("ß", "ss");

        // Minuscule
        s = s.toLowerCase();

        // Remplace tout caractère non [a-z0-9] par un espace
        s = NON_ALNUM.matcher(s).replaceAll(" ");

        // Compactage
        s = MULTI_SPACE.matcher(s).replaceAll(" ").trim();

        return s;
    }

    /**
     * Tokenise un texte après normalisation (séparateur = espace).
     */
    public static List<String> tokenize(String input) {
        String n = normalize(input);
        if (n.isEmpty()) return List.of();
        String[] parts = n.split(" ");
        List<String> out = new ArrayList<>(parts.length);
        for (String p : parts) {
            if (!p.isBlank()) out.add(p);
        }
        return out;
    }

    /**
     * Utile pour faire un "contains" avec notion de frontières simples :
     * renvoie la chaîne normalisée, entourée d'espaces uniques.
     * Exemple : " a b c " pour éviter les faux positifs.
     */
    public static String normalizeWithBoundaries(String input) {
        String n = normalize(input);
        return n.isEmpty() ? " " : (" " + n + " ");
    }
}
