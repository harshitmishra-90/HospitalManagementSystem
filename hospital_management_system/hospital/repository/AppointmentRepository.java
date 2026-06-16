package hospital.repository;

import hospital.model.Appointment;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class AppointmentRepository {
    private final Map<String, Appointment> appointments = new LinkedHashMap<>();
    private int idCounter = 5000;

    public String generateId() {
        return "APT" + (++idCounter);
    }

    public void save(Appointment appointment) {
        appointments.put(appointment.getAppointmentId(), appointment);
    }

    public Optional<Appointment> findById(String id) {
        return Optional.ofNullable(appointments.get(id));
    }

    public List<Appointment> findAll() {
        return new ArrayList<>(appointments.values());
    }

    public List<Appointment> findByPatientId(String patientId) {
        return appointments.values().stream()
                .filter(a -> a.getPatientId().equals(patientId))
                .sorted(Comparator.comparing(Appointment::getAppointmentDate))
                .collect(Collectors.toList());
    }

    public List<Appointment> findByDoctorId(String doctorId) {
        return appointments.values().stream()
                .filter(a -> a.getDoctorId().equals(doctorId))
                .sorted(Comparator.comparing(Appointment::getAppointmentDate))
                .collect(Collectors.toList());
    }

    public List<Appointment> findByDate(LocalDate date) {
        return appointments.values().stream()
                .filter(a -> a.getAppointmentDate().equals(date))
                .sorted(Comparator.comparing(Appointment::getAppointmentTime))
                .collect(Collectors.toList());
    }

    public List<Appointment> findByStatus(Appointment.Status status) {
        return appointments.values().stream()
                .filter(a -> a.getStatus() == status)
                .collect(Collectors.toList());
    }

    public boolean hasConflict(String doctorId, LocalDate date, java.time.LocalTime time) {
        return appointments.values().stream()
                .anyMatch(a -> a.getDoctorId().equals(doctorId)
                        && a.getAppointmentDate().equals(date)
                        && a.getAppointmentTime().equals(time)
                        && a.getStatus() == Appointment.Status.SCHEDULED);
    }

    public boolean delete(String id) {
        return appointments.remove(id) != null;
    }

    public boolean exists(String id) {
        return appointments.containsKey(id);
    }

    public int count() {
        return appointments.size();
    }
}
