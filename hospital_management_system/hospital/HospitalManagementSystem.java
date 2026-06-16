package hospital;

import hospital.model.Appointment;
import hospital.model.Doctor;
import hospital.model.Patient;
import hospital.repository.AppointmentRepository;
import hospital.repository.DoctorRepository;
import hospital.repository.PatientRepository;
import hospital.service.AppointmentService;
import hospital.service.DoctorService;
import hospital.service.PatientService;
import hospital.util.ConsoleUtils;
import hospital.util.DataSeeder;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static hospital.util.ConsoleUtils.*;

public class HospitalManagementSystem {

    private final PatientService     patientService;
    private final DoctorService      doctorService;
    private final AppointmentService appointmentService;

    public HospitalManagementSystem() {
        PatientRepository     patientRepo     = new PatientRepository();
        DoctorRepository      doctorRepo      = new DoctorRepository();
        AppointmentRepository appointmentRepo = new AppointmentRepository();

        this.patientService     = new PatientService(patientRepo);
        this.doctorService      = new DoctorService(doctorRepo);
        this.appointmentService = new AppointmentService(appointmentRepo, patientRepo, doctorRepo);

        DataSeeder.seed(patientService, doctorService, appointmentService);
    }

    // ═══════════════════════════════════════════════════════
    //  MAIN MENU
    // ═══════════════════════════════════════════════════════

    public void run() {
        printBanner();
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = promptInt("Select option", 0, 4);
            switch (choice) {
                case 1 -> patientMenu();
                case 2 -> doctorMenu();
                case 3 -> appointmentMenu();
                case 4 -> showDashboard();
                case 0 -> running = false;
            }
        }
        System.out.println(CYAN + BOLD + "\n  Thank you for using MediCare HMS. Goodbye!\n" + RESET);
    }

    private void printBanner() {
        System.out.println(CYAN + BOLD);
        System.out.println("  ╔══════════════════════════════════════════════════╗");
        System.out.println("  ║       🏥  MediCare Hospital Management System    ║");
        System.out.println("  ║          Patient · Doctor · Appointment          ║");
        System.out.println("  ╚══════════════════════════════════════════════════╝");
        System.out.println(RESET);
        printInfo("System loaded with demo data. Ready to use.");
        System.out.println();
    }

    private void printMainMenu() {
        System.out.println(PURPLE + BOLD + "\n  ══ MAIN MENU ══" + RESET);
        System.out.println("  1. 🧑‍⚕️  Patient Management");
        System.out.println("  2. 👨‍⚕️  Doctor Management");
        System.out.println("  3. 📅  Appointment Management");
        System.out.println("  4. 📊  Dashboard / Statistics");
        System.out.println("  0. 🚪  Exit");
        printSeparator();
    }

    // ═══════════════════════════════════════════════════════
    //  PATIENT MENU
    // ═══════════════════════════════════════════════════════

    private void patientMenu() {
        boolean back = false;
        while (!back) {
            printHeader("PATIENT MANAGEMENT");
            System.out.println("  1. Add New Patient");
            System.out.println("  2. View Patient by ID");
            System.out.println("  3. View All Patients");
            System.out.println("  4. Search Patient by Name");
            System.out.println("  5. Search Patient by Blood Group");
            System.out.println("  6. Update Patient Information");
            System.out.println("  7. Delete Patient");
            System.out.println("  0. Back to Main Menu");
            printSeparator();

            int choice = promptInt("Select option", 0, 7);
            switch (choice) {
                case 1 -> addPatient();
                case 2 -> viewPatientById();
                case 3 -> viewAllPatients();
                case 4 -> searchPatientByName();
                case 5 -> searchPatientByBloodGroup();
                case 6 -> updatePatient();
                case 7 -> deletePatient();
                case 0 -> back = true;
            }
        }
    }

    private void addPatient() {
        printHeader("ADD NEW PATIENT");
        try {
            String name     = prompt("Full Name");
            LocalDate dob   = promptDate("Date of Birth");
            String gender   = prompt("Gender (Male/Female/Other)");
            String phone    = prompt("Phone (10 digits)");
            String email    = prompt("Email");
            String address  = prompt("Address");
            String blood    = prompt("Blood Group (A+/A-/B+/B-/AB+/AB-/O+/O-)");

            Patient p = patientService.addPatient(name, dob, gender, phone, email, address, blood);
            printSuccess("Patient registered successfully! ID: " + p.getPatientId());
            System.out.println(p);
        } catch (Exception e) {
            printError(e.getMessage());
        }
        pauseAndContinue();
    }

    private void viewPatientById() {
        printHeader("VIEW PATIENT");
        String id = prompt("Enter Patient ID");
        patientService.getPatient(id).ifPresentOrElse(
            p -> System.out.println(p),
            ()  -> printError("Patient not found with ID: " + id)
        );
        pauseAndContinue();
    }

    private void viewAllPatients() {
        printHeader("ALL PATIENTS");
        List<Patient> list = patientService.getAllPatients();
        if (list.isEmpty()) { printInfo("No patients registered."); }
        else {
            printInfo("Total patients: " + list.size());
            printSeparator();
            list.forEach(p -> {
                System.out.printf(BOLD + "  %-10s" + RESET + " %-22s  Age: %2d  Blood: %4s  Phone: %s%n",
                    p.getPatientId(), p.getName(), p.getAge(), p.getBloodGroup(), p.getPhone());
            });
        }
        pauseAndContinue();
    }

    private void searchPatientByName() {
        printHeader("SEARCH PATIENT BY NAME");
        String name = prompt("Enter name (partial ok)");
        List<Patient> results = patientService.searchByName(name);
        if (results.isEmpty()) { printInfo("No patients found matching: " + name); }
        else {
            printSuccess("Found " + results.size() + " patient(s):");
            results.forEach(p -> System.out.println(p));
        }
        pauseAndContinue();
    }

    private void searchPatientByBloodGroup() {
        printHeader("SEARCH BY BLOOD GROUP");
        String bg = prompt("Blood Group (e.g. A+, O-)");
        List<Patient> results = patientService.searchByBloodGroup(bg);
        if (results.isEmpty()) { printInfo("No patients found with blood group: " + bg); }
        else {
            printSuccess("Found " + results.size() + " patient(s) with blood group " + bg + ":");
            results.forEach(p -> System.out.printf("  %-10s %s  (Phone: %s)%n",
                    p.getPatientId(), p.getName(), p.getPhone()));
        }
        pauseAndContinue();
    }

    private void updatePatient() {
        printHeader("UPDATE PATIENT");
        String id = prompt("Enter Patient ID");
        Optional<Patient> opt = patientService.getPatient(id);
        if (opt.isEmpty()) { printError("Patient not found: " + id); pauseAndContinue(); return; }

        System.out.println(opt.get());
        System.out.println("\n  Fields: name | phone | email | address | blood | history");
        String field = prompt("Field to update");
        String value = prompt("New value");

        try {
            patientService.updatePatient(id, field, value);
            printSuccess("Patient updated successfully.");
            patientService.getPatient(id).ifPresent(p -> System.out.println(p));
        } catch (Exception e) {
            printError(e.getMessage());
        }
        pauseAndContinue();
    }

    private void deletePatient() {
        printHeader("DELETE PATIENT");
        String id = prompt("Enter Patient ID to delete");
        patientService.getPatient(id).ifPresentOrElse(p -> {
            System.out.println(p);
            String confirm = prompt("Type 'YES' to confirm deletion");
            if ("YES".equals(confirm)) {
                patientService.deletePatient(id);
                printSuccess("Patient " + id + " deleted.");
            } else {
                printInfo("Deletion cancelled.");
            }
        }, () -> printError("Patient not found: " + id));
        pauseAndContinue();
    }

    // ═══════════════════════════════════════════════════════
    //  DOCTOR MENU
    // ═══════════════════════════════════════════════════════

    private void doctorMenu() {
        boolean back = false;
        while (!back) {
            printHeader("DOCTOR MANAGEMENT");
            System.out.println("  1. Add New Doctor");
            System.out.println("  2. View Doctor by ID");
            System.out.println("  3. View All Doctors");
            System.out.println("  4. Search Doctor by Name");
            System.out.println("  5. Search by Specialization");
            System.out.println("  6. View Available Doctors");
            System.out.println("  7. Update Doctor Information");
            System.out.println("  8. Delete Doctor");
            System.out.println("  0. Back to Main Menu");
            printSeparator();

            int choice = promptInt("Select option", 0, 8);
            switch (choice) {
                case 1 -> addDoctor();
                case 2 -> viewDoctorById();
                case 3 -> viewAllDoctors();
                case 4 -> searchDoctorByName();
                case 5 -> searchDoctorBySpec();
                case 6 -> viewAvailableDoctors();
                case 7 -> updateDoctor();
                case 8 -> deleteDoctor();
                case 0 -> back = true;
            }
        }
    }

    private void addDoctor() {
        printHeader("ADD NEW DOCTOR");
        try {
            String name  = prompt("Full Name (with Dr. prefix)");
            String spec  = prompt("Specialization");
            String phone = prompt("Phone (10 digits)");
            String email = prompt("Email");
            String qual  = prompt("Qualification (e.g. MBBS, MD)");
            int    exp   = promptInt("Years of Experience", 0, 60);

            Doctor d = doctorService.addDoctor(name, spec, phone, email, qual, exp);
            printSuccess("Doctor registered! ID: " + d.getDoctorId());
            System.out.println(d);
        } catch (Exception e) {
            printError(e.getMessage());
        }
        pauseAndContinue();
    }

    private void viewDoctorById() {
        printHeader("VIEW DOCTOR");
        String id = prompt("Enter Doctor ID");
        doctorService.getDoctor(id).ifPresentOrElse(
            d -> System.out.println(d),
            ()  -> printError("Doctor not found: " + id)
        );
        pauseAndContinue();
    }

    private void viewAllDoctors() {
        printHeader("ALL DOCTORS");
        List<Doctor> list = doctorService.getAllDoctors();
        if (list.isEmpty()) { printInfo("No doctors registered."); }
        else {
            printInfo("Total doctors: " + list.size());
            printSeparator();
            list.forEach(d -> System.out.printf(
                BOLD + "  %-8s" + RESET + " %-24s  %-20s  %2d yrs  %s%n",
                d.getDoctorId(), d.getName(), d.getSpecialization(),
                d.getExperienceYears(), d.isAvailable() ? GREEN+"✔"+RESET : RED+"✘"+RESET));
        }
        pauseAndContinue();
    }

    private void searchDoctorByName() {
        printHeader("SEARCH DOCTOR BY NAME");
        String name = prompt("Enter name");
        doctorService.searchByName(name).forEach(d -> System.out.println(d));
        pauseAndContinue();
    }

    private void searchDoctorBySpec() {
        printHeader("SEARCH BY SPECIALIZATION");
        String spec = prompt("Specialization (e.g. Cardiology)");
        List<Doctor> list = doctorService.searchBySpecialization(spec);
        if (list.isEmpty()) printInfo("No doctors found for: " + spec);
        else list.forEach(d -> System.out.println(d));
        pauseAndContinue();
    }

    private void viewAvailableDoctors() {
        printHeader("AVAILABLE DOCTORS");
        List<Doctor> list = doctorService.getAvailableDoctors();
        if (list.isEmpty()) printInfo("No doctors currently available.");
        else list.forEach(d -> System.out.printf("  %-8s %-24s  %s%n",
                d.getDoctorId(), d.getName(), d.getSpecialization()));
        pauseAndContinue();
    }

    private void updateDoctor() {
        printHeader("UPDATE DOCTOR");
        String id = prompt("Enter Doctor ID");
        Optional<Doctor> opt = doctorService.getDoctor(id);
        if (opt.isEmpty()) { printError("Doctor not found: " + id); pauseAndContinue(); return; }

        System.out.println(opt.get());
        System.out.println("\n  Fields: name | specialization | phone | email | qualification | experience | time | status");
        String field = prompt("Field to update");
        String value = prompt("New value");

        try {
            doctorService.updateDoctor(id, field, value);
            printSuccess("Doctor updated.");
        } catch (Exception e) {
            printError(e.getMessage());
        }
        pauseAndContinue();
    }

    private void deleteDoctor() {
        printHeader("DELETE DOCTOR");
        String id = prompt("Enter Doctor ID");
        doctorService.getDoctor(id).ifPresentOrElse(d -> {
            System.out.println(d);
            String confirm = prompt("Type 'YES' to confirm");
            if ("YES".equals(confirm)) {
                doctorService.deleteDoctor(id);
                printSuccess("Doctor " + id + " deleted.");
            } else printInfo("Cancelled.");
        }, () -> printError("Doctor not found: " + id));
        pauseAndContinue();
    }

    // ═══════════════════════════════════════════════════════
    //  APPOINTMENT MENU
    // ═══════════════════════════════════════════════════════

    private void appointmentMenu() {
        boolean back = false;
        while (!back) {
            printHeader("APPOINTMENT MANAGEMENT");
            System.out.println("  1. Schedule Appointment");
            System.out.println("  2. View Appointment by ID");
            System.out.println("  3. View All Appointments");
            System.out.println("  4. View by Patient ID");
            System.out.println("  5. View by Doctor ID");
            System.out.println("  6. View by Date");
            System.out.println("  7. View by Status");
            System.out.println("  8. Update Appointment Status");
            System.out.println("  9. Add Doctor Notes");
            System.out.println(" 10. Cancel Appointment");
            System.out.println("  0. Back to Main Menu");
            printSeparator();

            int choice = promptInt("Select option", 0, 10);
            switch (choice) {
                case 1  -> scheduleAppointment();
                case 2  -> viewAppointmentById();
                case 3  -> viewAllAppointments();
                case 4  -> viewAppointmentsByPatient();
                case 5  -> viewAppointmentsByDoctor();
                case 6  -> viewAppointmentsByDate();
                case 7  -> viewAppointmentsByStatus();
                case 8  -> updateAppointmentStatus();
                case 9  -> addDoctorNotes();
                case 10 -> cancelAppointment();
                case 0  -> back = true;
            }
        }
    }

    private void scheduleAppointment() {
        printHeader("SCHEDULE APPOINTMENT");

        // Quick-view available doctors
        printInfo("Available doctors:");
        doctorService.getAvailableDoctors().forEach(d ->
            System.out.printf("  %-8s %-22s  %s%n", d.getDoctorId(), d.getName(), d.getSpecialization()));
        printSeparator();

        try {
            String patientId = prompt("Patient ID");
            String doctorId  = prompt("Doctor ID");
            LocalDate date   = promptDate("Appointment Date");
            LocalTime time   = promptTime("Appointment Time");
            String reason    = prompt("Reason for Visit");

            Appointment apt = appointmentService.scheduleAppointment(patientId, doctorId, date, time, reason);
            printSuccess("Appointment booked! ID: " + apt.getAppointmentId());
            System.out.println(apt);
        } catch (Exception e) {
            printError(e.getMessage());
        }
        pauseAndContinue();
    }

    private void viewAppointmentById() {
        printHeader("VIEW APPOINTMENT");
        String id = prompt("Appointment ID");
        appointmentService.getAppointment(id).ifPresentOrElse(
            a -> System.out.println(a),
            ()  -> printError("Appointment not found: " + id)
        );
        pauseAndContinue();
    }

    private void viewAllAppointments() {
        printHeader("ALL APPOINTMENTS");
        List<Appointment> list = appointmentService.getAllAppointments();
        if (list.isEmpty()) printInfo("No appointments found.");
        else {
            printInfo("Total: " + list.size());
            printSeparator();
            printAppointmentTable(list);
        }
        pauseAndContinue();
    }

    private void viewAppointmentsByPatient() {
        printHeader("APPOINTMENTS BY PATIENT");
        String pid = prompt("Patient ID");
        List<Appointment> list = appointmentService.getAppointmentsByPatient(pid);
        if (list.isEmpty()) printInfo("No appointments for patient: " + pid);
        else printAppointmentTable(list);
        pauseAndContinue();
    }

    private void viewAppointmentsByDoctor() {
        printHeader("APPOINTMENTS BY DOCTOR");
        String did = prompt("Doctor ID");
        List<Appointment> list = appointmentService.getAppointmentsByDoctor(did);
        if (list.isEmpty()) printInfo("No appointments for doctor: " + did);
        else printAppointmentTable(list);
        pauseAndContinue();
    }

    private void viewAppointmentsByDate() {
        printHeader("APPOINTMENTS BY DATE");
        LocalDate date = promptDate("Date");
        List<Appointment> list = appointmentService.getAppointmentsByDate(date);
        if (list.isEmpty()) printInfo("No appointments on: " + date);
        else printAppointmentTable(list);
        pauseAndContinue();
    }

    private void viewAppointmentsByStatus() {
        printHeader("APPOINTMENTS BY STATUS");
        System.out.println("  Statuses: SCHEDULED | COMPLETED | CANCELLED | NO_SHOW");
        String statusStr = prompt("Status").toUpperCase();
        try {
            Appointment.Status status = Appointment.Status.valueOf(statusStr);
            List<Appointment> list = appointmentService.getAppointmentsByStatus(status);
            if (list.isEmpty()) printInfo("No appointments with status: " + status);
            else printAppointmentTable(list);
        } catch (IllegalArgumentException e) {
            printError("Invalid status: " + statusStr);
        }
        pauseAndContinue();
    }

    private void updateAppointmentStatus() {
        printHeader("UPDATE APPOINTMENT STATUS");
        String id = prompt("Appointment ID");
        System.out.println("  Statuses: SCHEDULED | COMPLETED | CANCELLED | NO_SHOW");
        String statusStr = prompt("New Status").toUpperCase();
        try {
            Appointment.Status status = Appointment.Status.valueOf(statusStr);
            if (appointmentService.updateStatus(id, status))
                printSuccess("Status updated to: " + status);
            else
                printError("Appointment not found: " + id);
        } catch (IllegalArgumentException e) {
            printError("Invalid status.");
        }
        pauseAndContinue();
    }

    private void addDoctorNotes() {
        printHeader("ADD DOCTOR NOTES");
        String id    = prompt("Appointment ID");
        String notes = prompt("Notes / Diagnosis");
        if (appointmentService.updateNotes(id, notes))
            printSuccess("Notes saved.");
        else
            printError("Appointment not found: " + id);
        pauseAndContinue();
    }

    private void cancelAppointment() {
        printHeader("CANCEL APPOINTMENT");
        String id = prompt("Appointment ID");
        appointmentService.getAppointment(id).ifPresentOrElse(a -> {
            System.out.println(a);
            String confirm = prompt("Type 'YES' to cancel");
            if ("YES".equals(confirm)) {
                appointmentService.cancelAppointment(id);
                printSuccess("Appointment " + id + " cancelled.");
            } else printInfo("Cancelled operation.");
        }, () -> printError("Appointment not found: " + id));
        pauseAndContinue();
    }

    // ═══════════════════════════════════════════════════════
    //  DASHBOARD
    // ═══════════════════════════════════════════════════════

    private void showDashboard() {
        printHeader("HOSPITAL DASHBOARD");

        long scheduled  = appointmentService.getAppointmentsByStatus(Appointment.Status.SCHEDULED).size();
        long completed  = appointmentService.getAppointmentsByStatus(Appointment.Status.COMPLETED).size();
        long cancelled  = appointmentService.getAppointmentsByStatus(Appointment.Status.CANCELLED).size();
        long today      = appointmentService.getAppointmentsByDate(LocalDate.now()).size();
        long available  = doctorService.getAvailableDoctors().size();

        System.out.println(CYAN + BOLD);
        System.out.println("  ╔════════════════════════════════════════╗");
        System.out.printf ("  ║  👥 Total Patients    : %-14d║%n", patientService.getTotalCount());
        System.out.printf ("  ║  👨‍⚕️ Total Doctors      : %-14d║%n", doctorService.getTotalCount());
        System.out.printf ("  ║  ✅ Available Doctors  : %-14d║%n", available);
        System.out.printf ("  ║  📅 Total Appointments : %-14d║%n", appointmentService.getTotalCount());
        System.out.println("  ╠════════════════════════════════════════╣");
        System.out.printf ("  ║  🟡 Scheduled          : %-14d║%n", scheduled);
        System.out.printf ("  ║  🟢 Completed          : %-14d║%n", completed);
        System.out.printf ("  ║  🔴 Cancelled          : %-14d║%n", cancelled);
        System.out.printf ("  ║  📆 Today's Appts.     : %-14d║%n", today);
        System.out.println("  ╚════════════════════════════════════════╝");
        System.out.print(RESET);

        // Today's schedule
        if (today > 0) {
            System.out.println(YELLOW + BOLD + "\n  Today's Schedule:" + RESET);
            appointmentService.getAppointmentsByDate(LocalDate.now()).forEach(a ->
                System.out.printf("  %s  Patient: %-10s  Doctor: %-8s  %s%n",
                    a.getAppointmentTime(), a.getPatientId(), a.getDoctorId(), a.getReason()));
        }

        pauseAndContinue();
    }

    // ═══════════════════════════════════════════════════════
    //  HELPER
    // ═══════════════════════════════════════════════════════

    private void printAppointmentTable(List<Appointment> list) {
        System.out.printf(BOLD + "  %-10s %-10s %-10s %-12s %-8s %-12s %s%n" + RESET,
            "APT-ID", "PAT-ID", "DOC-ID", "DATE", "TIME", "STATUS", "REASON");
        printSeparator();
        list.forEach(a -> {
            String statusColor = switch (a.getStatus()) {
                case SCHEDULED -> YELLOW;
                case COMPLETED -> GREEN;
                case CANCELLED -> RED;
                case NO_SHOW   -> PURPLE;
            };
            System.out.printf("  %-10s %-10s %-10s %-12s %-8s %s%-12s%s %s%n",
                a.getAppointmentId(), a.getPatientId(), a.getDoctorId(),
                a.getAppointmentDate(), a.getAppointmentTime(),
                statusColor, a.getStatus(), RESET, a.getReason());
        });
    }

    // ═══════════════════════════════════════════════════════
    //  ENTRY POINT
    // ═══════════════════════════════════════════════════════

    public static void main(String[] args) {
        new HospitalManagementSystem().run();
    }
}
