package com.medapp.risk.dto;

import java.time.LocalDate;

/**
 * DTO minimal pour représenter un patient tel que renvoyé par le patient-service.
 *
 * Doit rester aligné avec les noms de champs exposés par /api/patients/{id} :

 */
public class PatientDto {
    public Long id;
    public String firstName;
    public String lastName;
    public LocalDate birthDate;              // format ISO: yyyy-MM-dd
    public String gender;                    // "M" / "F"
    public String address;
    public String phone;
    public String informationsPersonnelles;

    public PatientDto() {}

    public PatientDto(Long id,
                      String firstName,
                      String lastName,
                      LocalDate birthDate,
                      String gender,
                      String address,
                      String phone,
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
    
    
}
