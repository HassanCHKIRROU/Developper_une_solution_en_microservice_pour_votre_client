package com.medapp.risk.domain;

/**
 * Niveaux de risque de diabète calculés par le service.
 *
 * L’énum conserve aussi un libellé "métier" 
 * afin de pouvoir l’exposer tel quel côté API ou l’afficher côté UI.
 */
public enum RiskLevel {
	
	
    NONE("None"),
    BORDERLINE("Borderline"),
    IN_DANGER("In Danger"),
    EARLY_ONSET("Early onset");
	

    private final String label;

    RiskLevel(String label) {
        this.label = label;
    }

    /** Libellé prêt à afficher côté front. */
    public String getLabel() {
        return label;
    }
}
