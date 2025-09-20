package com.medapp.notes.dto;

import java.time.Instant;

public class NoteResponseDTO {
  private String id;
  private Long patientId;
  private String content;
  private Instant createdAt;

  public NoteResponseDTO() {}
  public NoteResponseDTO(String id, Long patientId, String content, Instant createdAt) {
    this.id = id; this.patientId = patientId; this.content = content; this.createdAt = createdAt;
  }

  public String getId() { return id; }
  public Long getPatientId() { return patientId; }
  public String getContent() { return content; }
  public Instant getCreatedAt() { return createdAt; }
}
