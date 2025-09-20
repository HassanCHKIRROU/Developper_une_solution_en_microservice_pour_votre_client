package com.medapp.front.web;

import java.time.Instant;

/**
 * DTO pour l’historique des notes d’un patient (affichage côté front).
 * Correspond au JSON renvoyé par /api/notes du note-service via la Gateway.
 */
public class NoteDto {
	
	
  private String id;
  private Long patientId;
  private String content;
  private Instant createdAt; // affiché en lecture seule

  //Getters et Setters
  public String getId() { return id; }
  public void setId(String id) { this.id = id; }

  public Long getPatientId() { return patientId; }
  public void setPatientId(Long patientId) { this.patientId = patientId; }

  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }

  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
