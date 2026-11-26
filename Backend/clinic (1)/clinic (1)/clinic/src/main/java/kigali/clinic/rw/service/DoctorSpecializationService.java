package kigali.clinic.rw.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import kigali.clinic.rw.domain.Doctor;
import kigali.clinic.rw.domain.Specialization;
import kigali.clinic.rw.repository.DoctorRepository;
import kigali.clinic.rw.repository.SpecializationRepository;

@Service
public class DoctorSpecializationService {

    private final DoctorRepository doctors;
    private final SpecializationRepository specializations;

    public DoctorSpecializationService(
            DoctorRepository doctors,
            SpecializationRepository specializations) {
        this.doctors = doctors;
        this.specializations = specializations;
    }

    @Transactional
    public Doctor assign(UUID doctorId, UUID specializationId) {
        Doctor doctor = findDoctor(doctorId);
        Specialization specialization = findSpecialization(specializationId);

        boolean alreadyLinked = specialization.getDoctors().stream()
                .anyMatch(doctorInSpecialization -> doctorInSpecialization.getId().equals(doctorId));

        if (alreadyLinked) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Doctor already has that specialization");
        }

        specialization.getDoctors().add(doctor);
        doctor.getSpecializations().add(specialization);
        specializations.save(specialization);
        return doctor;
    }

    @Transactional(readOnly = true)
    public List<Specialization> getSpecializationsOfDoctor(UUID doctorId) {
        Doctor doctor = findDoctor(doctorId);
        return new ArrayList<>(doctor.getSpecializations());
    }

    @Transactional
    public Doctor remove(UUID doctorId, UUID specializationId) {
        Doctor doctor = findDoctor(doctorId);
        Specialization specialization = findSpecialization(specializationId);

        boolean removed = specialization.getDoctors()
                .removeIf(doctorInSpecialization -> doctorInSpecialization.getId().equals(doctorId));

        if (!removed) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Doctor does not have that specialization");
        }

        doctor.getSpecializations()
                .removeIf(doctorSpecialization -> doctorSpecialization.getId().equals(specializationId));
        specializations.save(specialization);
        return doctor;
    }

    private Doctor findDoctor(UUID id) {
        return doctors.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "The doctor with that id does not exist"));
    }

    private Specialization findSpecialization(UUID id) {
        return specializations.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "The specialization with that id does not exist"));
    }
}
