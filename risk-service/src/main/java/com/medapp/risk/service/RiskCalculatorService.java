package com.medapp.risk.service;

import com.medapp.risk.client.NotesClient;
import com.medapp.risk.client.PatientClient;
import com.medapp.risk.dto.NoteDto;
import com.medapp.risk.dto.PatientDto;
import com.medapp.risk.dto.RiskReportDto;
import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class RiskCalculatorService {

    private final PatientClient patientClient;
    private final NotesClient notesClient;

    public RiskCalculatorService(PatientClient patientClient, NotesClient notesClient) {
        this.patientClient = patientClient;
        this.notesClient = notesClient;
    }

    /* ==================== API métier principale ==================== */

    public RiskReportDto calculateRiskReport(Long patientId) {
        // 1) Récupérer patient + notes
        PatientDto p = patientClient.getPatient(patientId);
        List<NoteDto> notes = notesClient.getNotesForPatient(patientId);

        // 2) Calculs
        int age = computeAge(p.getBirthDate());
        int triggerCount = countUniqueTriggers(notes);
        String level = computeLevel(p.getGender(), age, triggerCount);

        // 3) Construire la réponse
        return new RiskReportDto(
                patientId,              // <- ici la correction
                p.getFirstName(),
                p.getLastName(),
                age,
                p.getGender(),
                triggerCount,
                level
        );
    }


    /* ==================== Règles métier ==================== */

    private int computeAge(LocalDate birthDate) {
        if (birthDate == null) return 0;
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    /**
     * Compte le nombre de déclencheurs DISTINCTS trouvés dans l’ensemble des notes.
     * Accent-insensible / casse-insensible.
     */
    private int countUniqueTriggers(List<NoteDto> notes) {
        // Concaténation simple (sans Stream pour éviter l’erreur d’inférence de types)
        StringBuilder sb = new StringBuilder();
        if (notes != null) {
            for (NoteDto n : notes) {
                if (n != null && n.getContent() != null) {
                    sb.append(' ').append(n.getContent());
                }
            }
        }
        String norm = normalize(sb.toString());

        int count = 0;
        for (Pattern p : TRIGGER_PATTERNS) {
            if (p.matcher(norm).find()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Applique les règles demandées :
     * - None : aucun déclencheur
     * - Borderline : 2..5 déclencheurs et âge > 30
     * - In Danger :
     *      * <30 ans : H => 3 déclencheurs ; F => 4 déclencheurs
     *      * >30 ans : 6 ou 7 déclencheurs
     * - Early onset :
     *      * <30 ans : H => >=5 ; F => >=7
     *      * >30 ans : >=8
     */
    private String computeLevel(String gender, int age, int triggers) {
        String g = (gender == null) ? "" : gender.trim().toUpperCase();

        if (triggers == 0) return "None";

        if (age > 30 && triggers >= 2 && triggers <= 5) {
            return "Borderline";
        }

        if (age < 30) {
            if ("M".equals(g)) {
                if (triggers == 3 || triggers == 4) return "In Danger";
                if (triggers >= 5) return "Early onset";
            } else { // F ou inconnu => on applique la règle F
                if (triggers == 4) return "In Danger";
                if (triggers >= 7) return "Early onset";
            }
        } else { // age >= 30 (les règles parlent de >30 ; on assimile 30+ pour rester simple)
            if (triggers == 6 || triggers == 7) return "In Danger";
            if (triggers >= 8) return "Early onset";
        }

        // Si aucune règle stricte ne s’est appliquée
        return "None";
    }

    /* ==================== Normalisation & Déclencheurs ==================== */

    private static String normalize(String s) {
        if (s == null) return "";
        String lower = s.toLowerCase();
        String noAccent = Normalizer.normalize(lower, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "");
        // remplace tout ce qui n'est pas lettre/chiffre par un espace unique
        return noAccent.replaceAll("[^a-z0-9]+", " ").trim();
    }

    // Déclencheurs (accent/casse gérés par normalize + regex)
    private static final Pattern[] TRIGGER_PATTERNS = new Pattern[]{
            Pattern.compile("\\bhemoglobine\\s*a1c\\b"),
            Pattern.compile("\\bmicroalbumine\\b"),
            Pattern.compile("\\btaille\\b"),
            Pattern.compile("\\bpoids\\b"),
            Pattern.compile("\\bfumeur\\b"),
            Pattern.compile("\\bfumeuse\\b"),
            Pattern.compile("\\banormal\\b"),
            Pattern.compile("\\bcholesterol\\b"),
            Pattern.compile("\\bvertiges\\b"),
            Pattern.compile("\\brechute\\b"),
            Pattern.compile("\\breaction\\b"),
            Pattern.compile("\\banticorps\\b")
    };
}
