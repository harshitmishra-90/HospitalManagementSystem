package hospital.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {

    public enum Status { SCHEDULED, COMPLETED, CANCELLED, NO_SHOW }

    private String appointmentId;
    private String patientId;
    private String doctorId;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private String reason;
    private Status status;
    private String notes;
    private LocalDate createdDate;

    public Appointment(String appointmentId, String patientId, String doctorId,
                       LocalDate appointmentDate, LocalTime appointmentTime, String reason) {
        this.appointmentId   = appointmentId;
        this.patientId       = patientId;
        this.doctorId        = doctorId;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.reason          = reason;
        this.status          = Status.SCHEDULED;
        this.notes           = "";
        this.createdDate     = LocalDate.now();
    }

    // Getters
    public String getAppointmentId()      { return appointmentId; }
    public String getPatientId()          { return patientId; }
    public String getDoctorId()           { return doctorId; }
    public LocalDate getAppointmentDate() { return appointmentDate; }
    public LocalTime getAppointmentTime() { return appointmentTime; }
    public String getReason()             { return reason; }
    public Status getStatus()             { return status; }
    public String getNotes()              { return notes; }
    public LocalDate getCreatedDate()     { return createdDate; }

    // Setters
    public void setAppointmentDate(LocalDate date) { this.appointmentDate = date; }
    public void setAppointmentTime(LocalTime time) { this.appointmentTime = time; }
    public void setReason(String reason)           { this.reason = reason; }
    public void setStatus(Status status)           { this.status = status; }
    public void setNotes(String notes)             { this.notes = notes; }

    @Override
    public String toString() {
        return String.format(
            "┌─────────────────────────────────────────────┐\n" +
            "│  Appointment ID : %-26s │\n" +
            "│  Patient ID     : %-26s │\n" +
            "│  Doctor ID      : %-26s │\n" +
            "│  Date           : %-26s │\n" +
            "│  Time           : %-26s │\n" +
            "│  Reason         : %-26s │\n" +
            "│  Status         : %-26s │\n" +
            "│  Notes          : %-26s │\n" +
            "│  Booked On      : %-26s │\n" +
            "└─────────────────────────────────────────────┘",
            appointmentId, patientId, doctorId,
            appointmentDate.toString(), appointmentTime.toString(),
            reason, status.toString(),
            notes.isEmpty() ? "None" : notes,
            createdDate.toString()
        );
    }
}
