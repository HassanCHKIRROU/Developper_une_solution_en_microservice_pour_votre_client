package com.medapp.patientservice.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

/**
 * DTO d'entrée pour la création d’un patient.
 *
 * <p>Objectif :
 * <ul>
 *   <li>Valider les données en amont .</li>
 *   <li>Ne pas exposer l’entité JPA vers l’extérieur.</li>
 * </ul>
 *
 * <p>Remarques :
 * <ul>
 *   <li>{@code gender} est reçu en String avec la contrainte M ou F
 *       (plus simple à valider qu’un {@code char}). Utilisez {@link #getGenderAsChar()}
 *       si la couche métier persiste un {@code char}.</li>
 *   <li>{@code informationsPersonnelles} est un champ optionnel (texte libre) qui
 *       sera affiché avec le dossier patient.</li>
 * </ul>
 */
public class PatientCreateDTO {

  /** Prénom (obligatoire, 60 caractères max). */
  @NotBlank
  @Size(max = 60)
  private String firstName;

  /** Nom (obligatoire, 60 caractères max). */
  @NotBlank
  @Size(max = 60)
  private String lastName;

  /** Date de naissance (obligatoire, dans le passé). */
  @NotNull
  @Past
  private LocalDate birthDate;

  /** Sexe biologique (obligatoire) : uniquement 'M' ou 'F'. */
  @NotBlank
  @Pattern(regexp = "^[MF]$")
  private String gender;

  /** Adresse (optionnelle, 120 caractères max). */
  @Size(max = 120)
  private String address;

  /** Téléphone (optionnel, 30 caractères max). */
  @Size(max = 30)
  private String phone;

  /**
   * Informations personnelles (optionnel, texte libre).
   * <p>Stocké côté DB dans une colonne TEXT.
   */
  @Size(max = 4000)
  private String informationsPersonnelles;

  /** Constructeur par défaut requis pour la (dé)sérialisation. */
  public PatientCreateDTO() {}

  // --- Getters / Setters ---

  public String getFirstName() { return firstName; }
  public void setFirstName(String firstName) { this.firstName = firstName; }

  public String getLastName() { return lastName; }
  public void setLastName(String lastName) { this.lastName = lastName; }

  public LocalDate getBirthDate() { return birthDate; }
  public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

  public String getGender() { return gender; }
  public void setGender(String gender) { this.gender = gender; }

  public String getAddress() { return address; }
  public void setAddress(String address) { this.address = address; }

  public String getPhone() { return phone; }
  public void setPhone(String phone) { this.phone = phone; }

  public String getInformationsPersonnelles() { return informationsPersonnelles; }
  public void setInformationsPersonnelles(String informationsPersonnelles) {
    this.informationsPersonnelles = informationsPersonnelles;
  }

  /**
   * Utilitaire : retourne le sexe sous forme de {@code char} ('M' ou 'F')
   * pour s’aligner avec l’entité JPA si nécessaire.
   */
  public char getGenderAsChar() {
    return gender != null && !gender.isEmpty() ? gender.charAt(0) : '\0';
  }
}
