package hospital.service;

import hospital.model.Patient;
import hospital.repository.PatientRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class PatientService {
    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public Patient addPatient(String name, LocalDate dob, String gender,
                               String phone, String email, String address, String bloodGroup) {
        validatePatientInput(name, phone, bloodGroup);
        String id = repository.generateId();
        Patient patient = new Patient(id, name, dob, gender, phone, email, address, bloodGroup);
        repository.save(patient);
        return patient;
    }

    public Optional<Patient> getPatient(String id) {
        return repository.findById(id);
    }

    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    public List<Patient> searchByName(String name) {
        return repository.findByName(name);
    }

    public List<Patient> searchByBloodGroup(String bloodGroup) {
        return repository.findByBloodGroup(bloodGroup);
    }

    public boolean updatePatient(String id, String field, String value) {
        Optional<Patient> opt = repository.findById(id);
        if (opt.isEmpty()) return false;

        Patient p = opt.get();
        switch (field.toLowerCase()) {
            case "name"    -> p.setName(value);
            case "phone"   -> p.setPhone(value);
            case "email"   -> p.setEmail(value);
            case "address" -> p.setAddress(value);
            case "blood"   -> p.setBloodGroup(value);
            case "history" -> p.setMedicalHistory(value);
            default -> throw new IllegalArgumentException("Unknown field: " + field);
        }
        repository.save(p);
        return true;
    }

    public boolean deletePatient(String id) {
        return repository.delete(id);
    }

    public int getTotalCount() {
        return repository.count();
    }

    private void validatePatientInput(String name, String phone, String bloodGroup) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Patient name cannot be empty.");
        if (phone == null || !phone.matches("\\d{10}"))
            throw new IllegalArgumentException("Phone must be 10 digits.");
        List<String> validBG = List.of("A+","A-","B+","B-","AB+","AB-","O+","O-");
        if (!validBG.contains(bloodGroup.toUpperCase()))
            throw new IllegalArgumentException("Invalid blood group. Valid: " + validBG);
    }
}
