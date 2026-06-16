package hospital.repository;

import hospital.model.Patient;

import java.util.*;
import java.util.stream.Collectors;

public class PatientRepository {
    private final Map<String, Patient> patients = new LinkedHashMap<>();
    private int idCounter = 1000;

    public String generateId() {
        return "PAT" + (++idCounter);
    }

    public void save(Patient patient) {
        patients.put(patient.getPatientId(), patient);
    }

    public Optional<Patient> findById(String id) {
        return Optional.ofNullable(patients.get(id));
    }

    public List<Patient> findAll() {
        return new ArrayList<>(patients.values());
    }

    public List<Patient> findByName(String name) {
        String lower = name.toLowerCase();
        return patients.values().stream()
                .filter(p -> p.getName().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    public List<Patient> findByBloodGroup(String bloodGroup) {
        return patients.values().stream()
                .filter(p -> p.getBloodGroup().equalsIgnoreCase(bloodGroup))
                .collect(Collectors.toList());
    }

    public boolean delete(String id) {
        return patients.remove(id) != null;
    }

    public boolean exists(String id) {
        return patients.containsKey(id);
    }

    public int count() {
        return patients.size();
    }
}
