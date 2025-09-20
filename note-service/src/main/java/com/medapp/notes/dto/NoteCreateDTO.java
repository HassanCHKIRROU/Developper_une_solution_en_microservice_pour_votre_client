package com.medapp.notes.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

public class NoteCreateDTO {
  @NotNull
  private Long patientId;
  @NotBlank
  private String content;

  public Long getPatientId() { return patientId; }
  public void setPatientId(Long patientId) { this.patientId = patientId; }
  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }
}
