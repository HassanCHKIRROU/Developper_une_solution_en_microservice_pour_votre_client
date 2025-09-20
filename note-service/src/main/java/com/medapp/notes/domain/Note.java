package com.medapp.notes.domain;

import java.time.Instant;
import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "notes")
public class Note {

  @Id
  private String id;

  /** Clé de référence SQL -> patients.id (évite toute copie de données : esprit 3NF) */
  @Indexed
  private Long patientId;

  /** Texte libre. On conserve la mise en forme (retours ligne, etc.). */
  private String content;

  @CreatedDate
  private Instant createdAt;

  @LastModifiedDate
  private Instant updatedAt;

  public Note() {}
  public Note(Long patientId, String content) {
    this.patientId = patientId;
    this.content = content;
  }

  public String getId() { return id; }
  public Long getPatientId() { return patientId; }
  public void setPatientId(Long patientId) { this.patientId = patientId; }
  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }
  public Instant getCreatedAt() { return createdAt; }
  public Instant getUpdatedAt() { return updatedAt; }
}
