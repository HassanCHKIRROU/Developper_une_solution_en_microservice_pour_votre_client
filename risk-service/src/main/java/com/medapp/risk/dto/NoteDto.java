package com.medapp.risk.dto;

import java.time.Instant;

/**
 * Représentation d'une note telle que renvoyée par le notes-service.
 * Champs nécessaires pour l'analyse des déclencheurs : id, patientId, content, createdAt.
 */
public class NoteDto {
    private String id;
    private Long patientId;
    private String content;
    private Instant createdAt;

    public NoteDto() {
    }

    public NoteDto(String id, Long patientId, String content, Instant createdAt) {
        this.id = id;
        this.patientId = patientId;
        this.content = content;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    /** Utilisé par le calcul des déclencheurs. */
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
