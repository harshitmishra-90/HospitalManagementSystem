package hospital.model;

import java.util.ArrayList;
import java.util.List;

public class Doctor {
    private String doctorId;
    private String name;
    private String specialization;
    private String phone;
    private String email;
    private String qualification;
    private int experienceYears;
    private List<String> availableDays;
    private String availableTime; // e.g. "09:00 - 17:00"
    private boolean available;

    public Doctor(String doctorId, String name, String specialization,
                  String phone, String email, String qualification, int experienceYears) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.phone = phone;
        this.email = email;
        this.qualification = qualification;
        this.experienceYears = experienceYears;
        this.availableDays = new ArrayList<>(List.of("Monday", "Tuesday", "Wednesday", "Thursday", "Friday"));
        this.availableTime = "09:00 - 17:00";
        this.available = true;
    }

    // Getters
    public String getDoctorId()          { return doctorId; }
    public String getName()              { return name; }
    public String getSpecialization()    { return specialization; }
    public String getPhone()             { return phone; }
    public String getEmail()             { return email; }
    public String getQualification()     { return qualification; }
    public int getExperienceYears()      { return experienceYears; }
    public List<String> getAvailableDays() { return availableDays; }
    public String getAvailableTime()     { return availableTime; }
    public boolean isAvailable()         { return available; }

    // Setters
    public void setName(String name)                     { this.name = name; }
    public void setSpecialization(String spec)           { this.specialization = spec; }
    public void setPhone(String phone)                   { this.phone = phone; }
    public void setEmail(String email)                   { this.email = email; }
    public void setQualification(String qual)            { this.qualification = qual; }
    public void setExperienceYears(int years)            { this.experienceYears = years; }
    public void setAvailableDays(List<String> days)      { this.availableDays = days; }
    public void setAvailableTime(String time)            { this.availableTime = time; }
    public void setAvailable(boolean available)          { this.available = available; }

    @Override
    public String toString() {
        return String.format(
            "┌─────────────────────────────────────────────┐\n" +
            "│  Doctor ID      : %-26s │\n" +
            "│  Name           : %-26s │\n" +
            "│  Specialization : %-26s │\n" +
            "│  Qualification  : %-26s │\n" +
            "│  Experience     : %-26s │\n" +
            "│  Phone          : %-26s │\n" +
            "│  Email          : %-26s │\n" +
            "│  Working Days   : %-26s │\n" +
            "│  Working Hours  : %-26s │\n" +
            "│  Status         : %-26s │\n" +
            "└─────────────────────────────────────────────┘",
            doctorId, name, specialization, qualification,
            experienceYears + " years", phone, email,
            String.join(", ", availableDays).substring(0, Math.min(26, String.join(", ", availableDays).length())),
            availableTime,
            available ? "Available" : "Unavailable"
        );
    }
}
