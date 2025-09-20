package com.medapp.risk.dto;

/**
 * DTO de réponse pour le rapport de risque.
 * Fournit un constructeur vide (pour Jackson) et
 * un constructeur complet utilisé par le service.
 */
public class RiskReportDto {

    private Long patientId;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;       // "M" ou "F"
    private int triggerCount;    // nombre de déclencheurs trouvés (uniques)
    private String level;        // "None", "Borderline", "In Danger", "Early onset"

    public RiskReportDto() {
        // requis par les serializers (Jackson)
    }

    public RiskReportDto(Long patientId,
                         String firstName,
                         String lastName,
                         int age,
                         String gender,
                         int triggerCount,
                         String level) {
        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.triggerCount = triggerCount;
        this.level = level;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getTriggerCount() {
        return triggerCount;
    }

    public void setTriggerCount(int triggerCount) {
        this.triggerCount = triggerCount;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }
}
