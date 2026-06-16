package hospital.model;

import java.time.LocalDate;
import java.time.Period;

public class Patient {
    private String patientId;
    private String name;
    private LocalDate dateOfBirth;
    private String gender;
    private String phone;
    private String email;
    private String address;
    private String bloodGroup;
    private String medicalHistory;
    private LocalDate registrationDate;

    public Patient(String patientId, String name, LocalDate dateOfBirth, String gender,
                   String phone, String email, String address, String bloodGroup) {
        this.patientId = patientId;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.bloodGroup = bloodGroup;
        this.medicalHistory = "";
        this.registrationDate = LocalDate.now();
    }

    public int getAge() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }

    // Getters
    public String getPatientId()       { return patientId; }
    public String getName()            { return name; }
    public LocalDate getDateOfBirth()  { return dateOfBirth; }
    public String getGender()          { return gender; }
    public String getPhone()           { return phone; }
    public String getEmail()           { return email; }
    public String getAddress()         { return address; }
    public String getBloodGroup()      { return bloodGroup; }
    public String getMedicalHistory()  { return medicalHistory; }
    public LocalDate getRegistrationDate() { return registrationDate; }

    // Setters
    public void setName(String name)               { this.name = name; }
    public void setDateOfBirth(LocalDate dob)      { this.dateOfBirth = dob; }
    public void setGender(String gender)           { this.gender = gender; }
    public void setPhone(String phone)             { this.phone = phone; }
    public void setEmail(String email)             { this.email = email; }
    public void setAddress(String address)         { this.address = address; }
    public void setBloodGroup(String bloodGroup)   { this.bloodGroup = bloodGroup; }
    public void setMedicalHistory(String history)  { this.medicalHistory = history; }

    @Override
    public String toString() {
        return String.format(
            "┌─────────────────────────────────────────────┐\n" +
            "│  Patient ID   : %-28s │\n" +
            "│  Name         : %-28s │\n" +
            "│  Age/DOB      : %d yrs (%-20s) │\n" +
            "│  Gender       : %-28s │\n" +
            "│  Blood Group  : %-28s │\n" +
            "│  Phone        : %-28s │\n" +
            "│  Email        : %-28s │\n" +
            "│  Address      : %-28s │\n" +
            "│  Registered   : %-28s │\n" +
            "│  Med. History : %-28s │\n" +
            "└─────────────────────────────────────────────┘",
            patientId, name, getAge(), dateOfBirth.toString(),
            gender, bloodGroup, phone, email, address,
            registrationDate.toString(),
            medicalHistory.isEmpty() ? "None" : medicalHistory
        );
    }
}
