package kigali.clinic.rw.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import kigali.clinic.rw.domain.Patient;
import kigali.clinic.rw.service.PatientService;

@RestController
@RequestMapping(value = "/api/patient")
public class PatientController {

    @Autowired
    private PatientService patientServ;

    @PostMapping(value = "/save")
    public ResponseEntity<Patient> savePatient(@RequestBody Patient patient) {
        return new ResponseEntity<>(patientServ.createPatient(patient), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        return new ResponseEntity<>(patientServ.getAllPatients(), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable UUID id) {
        return new ResponseEntity<>(patientServ.getPatientById(id), HttpStatus.OK);
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable UUID id, @RequestBody Patient patient) {
            return new ResponseEntity<>(patientServ.updatePatient(id, patient), HttpStatus.OK);
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<String> deletePatient(@PathVariable UUID id) {
             patientServ.deletePatient(id);
            return new ResponseEntity<>("Patient deleted successfully", HttpStatus.OK);
    }

    //A1
    @GetMapping("/by-last-name")
    public ResponseEntity<List<Patient>> getPatientsByLastName(@RequestParam String lastName){
        return new ResponseEntity<>(patientServ.getPatientsByLastName(lastName), HttpStatus.OK);
    }

    //B4
    @GetMapping("/of-doctor/{doctorId}")
    public ResponseEntity<List<Patient>> getPatientsOfDoctor(@PathVariable UUID doctorId){
        return new ResponseEntity<>(patientServ.getPatientsOfDoctor(doctorId), HttpStatus.OK);
    }

    //C2
    @GetMapping("/frequent")
    public ResponseEntity<List<Patient>> getFrequentPatients(@RequestParam long min){
        return new ResponseEntity<>(patientServ.getFrequentPatients(min), HttpStatus.OK);
    }
}
