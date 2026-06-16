package hospital.util;

import hospital.model.Appointment;
import hospital.service.AppointmentService;
import hospital.service.DoctorService;
import hospital.service.PatientService;

import java.time.LocalDate;
import java.time.LocalTime;

public class DataSeeder {

    public static void seed(PatientService ps, DoctorService ds, AppointmentService as) {
        // --- Patients ---
        ps.addPatient("Aarav Sharma",    LocalDate.of(1990,  3, 15), "Male",   "9876543210",
                "aarav@email.com",   "12 MG Road, Delhi",       "B+");
        ps.addPatient("Priya Patel",     LocalDate.of(1985,  7, 22), "Female", "9123456780",
                "priya@email.com",   "45 Park St, Mumbai",      "A+");
        ps.addPatient("Rohit Verma",     LocalDate.of(2000,  1, 10), "Male",   "9988776655",
                "rohit@email.com",   "78 Lake View, Bangalore", "O-");
        ps.addPatient("Sneha Gupta",     LocalDate.of(1975, 11,  5), "Female", "9871234560",
                "sneha@email.com",   "22 Ring Road, Chennai",   "AB+");
        ps.addPatient("Vikram Nair",     LocalDate.of(1965,  6, 30), "Male",   "9765432100",
                "vikram@email.com",  "5 Gandhi Nagar, Pune",    "A-");

        // --- Doctors ---
        ds.addDoctor("Dr. Anil Kapoor",   "Cardiology",       "9800001111",
                "anil@hospital.com",   "MBBS, MD (Cardiology)",  18);
        ds.addDoctor("Dr. Meena Iyer",    "Neurology",        "9800002222",
                "meena@hospital.com",  "MBBS, DM (Neurology)",   12);
        ds.addDoctor("Dr. Suresh Reddy",  "Orthopedics",      "9800003333",
                "suresh@hospital.com", "MBBS, MS (Ortho)",       9);
        ds.addDoctor("Dr. Kavita Singh",  "Pediatrics",       "9800004444",
                "kavita@hospital.com", "MBBS, DCH",              7);
        ds.addDoctor("Dr. Rajiv Mehta",   "General Medicine", "9800005555",
                "rajiv@hospital.com",  "MBBS",                   5);

        // --- Appointments ---
        try {
            as.scheduleAppointment("PAT1001", "DOC101",
                    LocalDate.now().plusDays(1), LocalTime.of(10, 0), "Chest pain checkup");
            as.scheduleAppointment("PAT1002", "DOC102",
                    LocalDate.now().plusDays(2), LocalTime.of(11, 30), "Migraine follow-up");
            as.scheduleAppointment("PAT1003", "DOC103",
                    LocalDate.now().plusDays(3), LocalTime.of(14, 0), "Knee pain");
            as.scheduleAppointment("PAT1004", "DOC104",
                    LocalDate.now().plusDays(1), LocalTime.of(9,  0), "Child vaccination");

            // Mark one as completed
            as.updateStatus("APT5001", Appointment.Status.COMPLETED);
        } catch (Exception ignored) {}
    }
}
