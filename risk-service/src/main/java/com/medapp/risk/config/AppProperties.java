package com.medapp.risk.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Propriétés externes du microservice.
 *
 *
 *
 * external:
 *   patient-base-url: http://patient-service:8081
 *   notes-base-url:   http://notes-service:8082
 *   basic-user:       admin         # (optionnel) si vos services sont protégés en Basic Auth via la gateway
 *   basic-pass:       admin123      # (optionnel)
 */
@ConfigurationProperties(prefix = "external")
public class AppProperties {

    /** Base URL de patient-service (ex: http://patient-service:8081) */
    private String patientBaseUrl;

    
    /** Base URL de note-service (ex: http://notes-service:8082) */
    private String notesBaseUrl;

    
    /** (Optionnel) utilisateur Basic Auth si nécessaire */
    private String basicUser;

    
    /** (Optionnel) mot de passe Basic Auth si nécessaire */
    private String basicPass;

    // Getters / Setters

    public String getPatientBaseUrl() {
        return patientBaseUrl;
    }

    public void setPatientBaseUrl(String patientBaseUrl) {
        this.patientBaseUrl = patientBaseUrl;
    }

    public String getNotesBaseUrl() {
        return notesBaseUrl;
    }

    public void setNotesBaseUrl(String notesBaseUrl) {
        this.notesBaseUrl = notesBaseUrl;
    }

    public String getBasicUser() {
        return basicUser;
    }

    public void setBasicUser(String basicUser) {
        this.basicUser = basicUser;
    }

    public String getBasicPass() {
        return basicPass;
    }

    public void setBasicPass(String basicPass) {
        this.basicPass = basicPass;
    }
}
