package kigali.clinic.rw.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import kigali.clinic.rw.domain.Patient;
import kigali.clinic.rw.repository.DoctorRepository;
import kigali.clinic.rw.repository.PatientRepository;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepo;

    @Autowired
    private DoctorRepository doctorRepo;

    public Patient createPatient(Patient patient) {
        return patientRepo.save(patient);
    }

    public List<Patient> getAllPatients() {
        return patientRepo.findAll();
    }

    public Patient getPatientById(UUID id) {
        return findOrThrow(id);
    }

    public Patient updatePatient(UUID id, Patient patientDetails) {
        Patient existing = findOrThrow(id);

        existing.setFirstName(patientDetails.getFirstName());
        existing.setLastName(patientDetails.getLastName());
        existing.setDateOfBirth(patientDetails.getDateOfBirth());

        return patientRepo.save(existing);
    }

    public void deletePatient(UUID id) {
        findOrThrow(id);
        patientRepo.deleteById(id);
    }

    //A1
    public List<Patient> getPatientsByLastName(String lastName) {
        return patientRepo.findByLastNameIgnoreCaseOrderByFirstNameAsc(lastName);
    }         
                     
    //B4
    public List<Patient> getPatientsOfDoctor(UUID doctorId) {
        if (!doctorRepo.existsById(doctorId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,"The doctor with that id does not exist");
        }
        return patientRepo.findByDoctorId(doctorId);
                
    }

    //C2
    public List<Patient> getFrequentPatients(long min) {
        return patientRepo.findFrequentVisitors(min);
    }

    private Patient findOrThrow(UUID id) {
        return patientRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "The patient with that id does not exist"));
    }
}
