package com.medapp.front.web;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

/**
 * DTO côté front pour désérialiser les réponses JSON du Gateway / Patient Service.
 *
 *  Les noms des propriétés DOIVENT correspondre exactement au JSON renvoyé par l'API :
 * id, firstName, lastName, birthDate, gender, address, phone, informationsPersonnelles.
 *
 * Choix techniques :
 * - Champs privés + getters/setters : compatible avec Jackson et Thymeleaf.
 * - birthDate en {@link LocalDate} : Spring Boot enregistre automatiquement JavaTimeModule
 *   (prise en charge des dates) et formate (yyyy-MM-dd). L’annotation @JsonFormat
 *   précise le format attendu côté désérialisation.
 * - gender en {@link String} pour éviter les soucis de mapping d’un char JSON.
 * - informationsPersonnelles ajouté (champ optionnel demandé).
 */
@JsonIgnoreProperties(ignoreUnknown = true) // ignore les champs en plus côté API (robustesse)
public class PatientDto {

    /** Identifiant technique du patient. */
    private Long id;

    /** Prénom. */
    private String firstName;

    /** Nom. */
    private String lastName;

    /** Date de naissance au format  (yyyy-MM-dd). */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate birthDate;

    /** Sexe ("M" ou "F"). */
    private String gender;

    /** Adresse postale (optionnel). */
    private String address;

    /** Téléphone (optionnel). */
    private String phone;

    /** Informations personnelles (optionnel). */
    private String informationsPersonnelles;

    /** Constructeur vide requis par Jackson. */
    public PatientDto() {}

    // --- Getters / Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getInformationsPersonnelles() {
        return informationsPersonnelles;
    }

    public void setInformationsPersonnelles(String informationsPersonnelles) {
        this.informationsPersonnelles = informationsPersonnelles;
    }

    /** Petit utilitaire pour l’affichage (facultatif dans les vues). */
    public String getFullName() {
        return (lastName != null ? lastName : "") + " " + (firstName != null ? firstName : "");
    }
}
