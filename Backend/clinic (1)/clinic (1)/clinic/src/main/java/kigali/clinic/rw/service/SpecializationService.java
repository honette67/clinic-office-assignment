package kigali.clinic.rw.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import kigali.clinic.rw.domain.Specialization;
import kigali.clinic.rw.repository.SpecializationRepository;

@Service
public class SpecializationService {

    @Autowired
    private SpecializationRepository specializationRepo;

   

    public Specialization createSpecialization(Specialization specialization) {
        return specializationRepo.save(specialization);
    }

    public List<Specialization> getAllSpecializations() {
        return specializationRepo.findAll();
    }

    public Specialization getSpecializationById(UUID id) {
        return specializationRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,"Specialization not found with id " + id));
    }

    public Specialization updateSpecialization(UUID id, Specialization specializationDetails) {
        Specialization existing = getSpecializationById(id);
        existing.setName(specializationDetails.getName());
        return specializationRepo.save(existing);
    }

    public void deleteSpecialization(UUID id) {
        if (!specializationRepo.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,"Specialization not found with id " + id);
        }
        specializationRepo.deleteById(id);
    }

    //B3
    public List<Specialization> getUnusedSpecializations(){
        return specializationRepo.findWithoutDoctors();
    }

   
}
