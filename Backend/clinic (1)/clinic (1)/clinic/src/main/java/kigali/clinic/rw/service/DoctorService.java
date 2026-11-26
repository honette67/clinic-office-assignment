package kigali.clinic.rw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import kigali.clinic.rw.domain.Doctor;
import kigali.clinic.rw.domain.Office;
import kigali.clinic.rw.repository.DoctorRepository;
import kigali.clinic.rw.repository.OfficeRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepo;

    @Autowired
    private OfficeRepository officeRepo;

    public Doctor createDoctor(Doctor doctor) {
        resolveOffice(doctor);
        checkOfficeIsFree(doctor.getOffice(), null);
        return doctorRepo.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepo.findAll();
    }

    public Doctor getDoctorById(UUID id) {
        return doctorRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,"Doctor not found with id " + id));
    }

    public Doctor updateDoctor(UUID id, Doctor doctorDetails) {
        Doctor existing = getDoctorById(id);

        existing.setFirstName(doctorDetails.getFirstName());
        existing.setLastName(doctorDetails.getLastName());
        existing.setDateOfBirth(doctorDetails.getDateOfBirth());

        if (doctorDetails.getOffice() != null) {
            resolveOffice(doctorDetails);
            checkOfficeIsFree(doctorDetails.getOffice(), id);
            existing.setOffice(doctorDetails.getOffice());
        }

        return doctorRepo.save(existing);
    }

    public void deleteDoctor(UUID id) {
        if (!doctorRepo.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,"Doctor not found with id " + id);
        }
        doctorRepo.deleteById(id);
    }

    //B1
    public List<Doctor> getDoctorsBySpecialization(String name){
        return doctorRepo.findBySpecializationName(name);
    }

    //B2
    public List<Doctor> getDoctorsWithoutOffice(){
        return doctorRepo.findByOfficeIsNullOrderByLastNameAsc();
    }

    private void resolveOffice(Doctor doctor){
        Office office = doctor.getOffice();

        if (office == null){
            return;
        }

        if(office.getId() == null){
            doctor.setOffice(null);
            return;
        }

        Office found = officeRepo.findById(office.getId())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "The office with that id does not exist"));
        
            doctor.setOffice(found);
        }
    
    private void checkOfficeIsFree(Office office, UUID currentDoctorId){
        if (office == null){
            return;
        }

        Optional<Doctor> occupant = doctorRepo.findByOfficeId(office.getId());

        if (occupant.isPresent() && !occupant.get().getId().equals(currentDoctorId)){
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "This office is already assigned to another doctor:"
                + occupant.get().getFirstName() + " "
                + occupant.get().getLastName());
            
        }
    }
   
}