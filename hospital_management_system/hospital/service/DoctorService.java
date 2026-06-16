package hospital.service;

import hospital.model.Doctor;
import hospital.repository.DoctorRepository;

import java.util.List;
import java.util.Optional;

public class DoctorService {
    private final DoctorRepository repository;

    public DoctorService(DoctorRepository repository) {
        this.repository = repository;
    }

    public Doctor addDoctor(String name, String specialization, String phone,
                             String email, String qualification, int experienceYears) {
        validateDoctorInput(name, phone);
        String id = repository.generateId();
        Doctor doctor = new Doctor(id, name, specialization, phone, email, qualification, experienceYears);
        repository.save(doctor);
        return doctor;
    }

    public Optional<Doctor> getDoctor(String id) {
        return repository.findById(id);
    }

    public List<Doctor> getAllDoctors() {
        return repository.findAll();
    }

    public List<Doctor> searchByName(String name) {
        return repository.findByName(name);
    }

    public List<Doctor> searchBySpecialization(String spec) {
        return repository.findBySpecialization(spec);
    }

    public List<Doctor> getAvailableDoctors() {
        return repository.findAvailable();
    }

    public boolean updateDoctor(String id, String field, String value) {
        Optional<Doctor> opt = repository.findById(id);
        if (opt.isEmpty()) return false;

        Doctor d = opt.get();
        switch (field.toLowerCase()) {
            case "name"           -> d.setName(value);
            case "specialization" -> d.setSpecialization(value);
            case "phone"          -> d.setPhone(value);
            case "email"          -> d.setEmail(value);
            case "qualification"  -> d.setQualification(value);
            case "experience"     -> d.setExperienceYears(Integer.parseInt(value));
            case "time"           -> d.setAvailableTime(value);
            case "status"         -> d.setAvailable(value.equalsIgnoreCase("available"));
            default -> throw new IllegalArgumentException("Unknown field: " + field);
        }
        repository.save(d);
        return true;
    }

    public boolean deleteDoctor(String id) {
        return repository.delete(id);
    }

    public int getTotalCount() {
        return repository.count();
    }

    private void validateDoctorInput(String name, String phone) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Doctor name cannot be empty.");
        if (phone == null || !phone.matches("\\d{10}"))
            throw new IllegalArgumentException("Phone must be 10 digits.");
    }
}
