package com.medapp.patientservice.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * DTO de réponse exposé par le microservice Patient.
 * <p>
 * Représente un dossier patient envoyé au client .
 * Inclut le champ optionnel {@code informationsPersonnelles}.
 */
public class PatientResponseDTO {

  /** Identifiant technique du patient. */
  private Long id;

  /** Prénom. */
  private String firstName;

  /** Nom de famille. */
  private String lastName;

  /** Date de naissance. */
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
  private LocalDate birthDate;

  /** Sexe biologique ('M' ou 'F'). */
  private char gender;

  /** Adresse postale (optionnel). */
  private String address;

  /** Téléphone (optionnel). */
  private String phone;

  /**
   * Informations personnelles (champ optionnel, texte libre).
   * Correspond à la colonne SQL {@code informations_personnelles}.
   */
  private String informationsPersonnelles;

  /** Constructeur sans argument (requis par certains frameworks de sérialisation). */
  public PatientResponseDTO() {}

  /**
   * Constructeur complet.
   *
   * @param id                        identifiant
   * @param firstName                 prénom
   * @param lastName                  nom
   * @param birthDate                 date de naissance
   * @param gender                    sexe ('M'/'F')
   * @param address                   adresse (optionnel)
   * @param phone                     téléphone (optionnel)
   * @param informationsPersonnelles  informations personnelles (optionnel)
   */
  public PatientResponseDTO(Long id, String firstName, String lastName,
                            LocalDate birthDate, char gender,
                            String address, String phone,
                            String informationsPersonnelles) {
    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.birthDate = birthDate;
    this.gender = gender;
    this.address = address;
    this.phone = phone;
    this.informationsPersonnelles = informationsPersonnelles;
  }
  
  //Getters et Setters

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
