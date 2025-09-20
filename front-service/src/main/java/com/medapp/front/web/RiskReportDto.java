package com.medapp.front.web;

/**
 *Represente la repense du microservice riskservice 
 */
public class RiskReportDto {
	
	
    private Long patientId;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private int triggerCount;
    private String level;

    
    //Constructeur
    public RiskReportDto() {}
    
    
   //Getters & Setters
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public int getTriggerCount() { return triggerCount; }
    public void setTriggerCount(int triggerCount) { this.triggerCount = triggerCount; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
}
