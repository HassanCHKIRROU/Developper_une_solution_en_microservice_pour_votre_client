package com.medapp.patientservice.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Entité JPA représentant un patient.
 * <p>
 *  toutes les colonnes décrivent uniquement le patient et dépendent de la clé primaire {@code id}.
 * Le champ optionnel {@code informationsPersonnelles} stocke des informations personnelles (texte libre).
 */
@Entity
@Table(name = "patients")
public class Patient {

  /** Identifiant technique du patient (PK). */
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  /** Prénom (non nul). */
  @Column(name = "first_name", nullable = false, length = 60)
  private String firstName;

  /** Nom (non nul). */
  @Column(name = "last_name", nullable = false, length = 60)
  private String lastName;

  /** Date de naissance (non nulle). */
  @Column(name = "birth_date", nullable = false)
  private LocalDate birthDate;

  /** Sexe biologique : 'M' ou 'F' (non nul). */
  @Column(name = "gender", nullable = false, length = 1)
  private char gender;

  /** Adresse (optionnelle). */
  @Column(length = 120)
  private String address;

  /** Téléphone (optionnel). */
  @Column(length = 30)
  private String phone;

  /**
   * Informations personnelles (optionnelles) : texte libre affiché avec le dossier.
   * Colonne SQL de type TEXT pour rester souple .
   */
  @Column(name = "informations_personnelles", columnDefinition = "TEXT")
  private String informationsPersonnelles;

  // --- Getters / Setters ---

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getFirstName() { return firstName; }
  public void setFirstName(String firstName) { this.firstName = firstName; }

  public String getLastName() { return lastName; }
  public void setLastName(String lastName) { this.lastName = lastName; }

  public LocalDate getBirthDate() { return birthDate; }
  public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

  public char getGender() { return gender; }
  public void setGender(char gender) { this.gender = gender; }

  public String getAddress() { return address; }
  public void setAddress(String address) { this.address = address; }

  public String getPhone() { return phone; }
  public void setPhone(String phone) { this.phone = phone; }

  public String getInformationsPersonnelles() { return informationsPersonnelles; }
  public void setInformationsPersonnelles(String informationsPersonnelles) {
    this.informationsPersonnelles = informationsPersonnelles;
  }
}
