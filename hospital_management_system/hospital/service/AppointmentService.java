package hospital.service;

import hospital.model.Appointment;
import hospital.repository.AppointmentRepository;
import hospital.repository.DoctorRepository;
import hospital.repository.PatientRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public class AppointmentService {
    private final AppointmentRepository appointmentRepo;
    private final PatientRepository patientRepo;
    private final DoctorRepository doctorRepo;

    public AppointmentService(AppointmentRepository appointmentRepo,
                               PatientRepository patientRepo,
                               DoctorRepository doctorRepo) {
        this.appointmentRepo = appointmentRepo;
        this.patientRepo     = patientRepo;
        this.doctorRepo      = doctorRepo;
    }

    public Appointment scheduleAppointment(String patientId, String doctorId,
                                            LocalDate date, LocalTime time, String reason) {
        if (!patientRepo.exists(patientId))
            throw new IllegalArgumentException("Patient ID not found: " + patientId);
        if (!doctorRepo.exists(doctorId))
            throw new IllegalArgumentException("Doctor ID not found: " + doctorId);
        if (date.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Appointment date cannot be in the past.");
        if (appointmentRepo.hasConflict(doctorId, date, time))
            throw new IllegalStateException("Doctor already has an appointment at this time.");

        String id = appointmentRepo.generateId();
        Appointment apt = new Appointment(id, patientId, doctorId, date, time, reason);
        appointmentRepo.save(apt);
        return apt;
    }

    public Optional<Appointment> getAppointment(String id) {
        return appointmentRepo.findById(id);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepo.findAll();
    }

    public List<Appointment> getAppointmentsByPatient(String patientId) {
        return appointmentRepo.findByPatientId(patientId);
    }

    public List<Appointment> getAppointmentsByDoctor(String doctorId) {
        return appointmentRepo.findByDoctorId(doctorId);
    }

    public List<Appointment> getAppointmentsByDate(LocalDate date) {
        return appointmentRepo.findByDate(date);
    }

    public List<Appointment> getAppointmentsByStatus(Appointment.Status status) {
        return appointmentRepo.findByStatus(status);
    }

    public boolean updateStatus(String id, Appointment.Status newStatus) {
        Optional<Appointment> opt = appointmentRepo.findById(id);
        if (opt.isEmpty()) return false;
        opt.get().setStatus(newStatus);
        appointmentRepo.save(opt.get());
        return true;
    }

    public boolean updateNotes(String id, String notes) {
        Optional<Appointment> opt = appointmentRepo.findById(id);
        if (opt.isEmpty()) return false;
        opt.get().setNotes(notes);
        appointmentRepo.save(opt.get());
        return true;
    }

    public boolean cancelAppointment(String id) {
        return updateStatus(id, Appointment.Status.CANCELLED);
    }

    public int getTotalCount() {
        return appointmentRepo.count();
    }
}
