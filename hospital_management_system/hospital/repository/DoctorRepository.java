package hospital.repository;

import hospital.model.Doctor;

import java.util.*;
import java.util.stream.Collectors;

public class DoctorRepository {
    private final Map<String, Doctor> doctors = new LinkedHashMap<>();
    private int idCounter = 100;

    public String generateId() {
        return "DOC" + (++idCounter);
    }

    public void save(Doctor doctor) {
        doctors.put(doctor.getDoctorId(), doctor);
    }

    public Optional<Doctor> findById(String id) {
        return Optional.ofNullable(doctors.get(id));
    }

    public List<Doctor> findAll() {
        return new ArrayList<>(doctors.values());
    }

    public List<Doctor> findByName(String name) {
        String lower = name.toLowerCase();
        return doctors.values().stream()
                .filter(d -> d.getName().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    public List<Doctor> findBySpecialization(String spec) {
        String lower = spec.toLowerCase();
        return doctors.values().stream()
                .filter(d -> d.getSpecialization().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    public List<Doctor> findAvailable() {
        return doctors.values().stream()
                .filter(Doctor::isAvailable)
                .collect(Collectors.toList());
    }

    public boolean delete(String id) {
        return doctors.remove(id) != null;
    }

    public boolean exists(String id) {
        return doctors.containsKey(id);
    }

    public int count() {
        return doctors.size();
    }
}
