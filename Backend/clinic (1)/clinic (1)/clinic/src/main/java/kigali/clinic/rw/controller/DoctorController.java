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

import kigali.clinic.rw.domain.Doctor;
import kigali.clinic.rw.service.DoctorService;

@RestController
@RequestMapping(value = "/api/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorServ;

    @PostMapping(value = "/save")
    public ResponseEntity<Doctor> saveDoctor(@RequestBody Doctor doctor) {
       return new ResponseEntity<>(doctorServ.createDoctor(doctor), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return new ResponseEntity<>(doctorServ.getAllDoctors(), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable UUID id) {
        return new ResponseEntity<>(doctorServ.getDoctorById(id), HttpStatus.OK);
      }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable UUID id, @RequestBody Doctor doctor) {
        return new ResponseEntity<>(doctorServ.updateDoctor(id, doctor), HttpStatus.OK);
      }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<String> deleteDoctor(@PathVariable UUID id) {
         doctorServ.deleteDoctor(id);
            return new ResponseEntity<>("Doctor deleted successfully", HttpStatus.OK);
     }

     //B1
     @GetMapping("/by-specialization")
     public ResponseEntity<List<Doctor>> getDoctorsBySpecialization(@RequestParam String name){
        return new ResponseEntity<>(doctorServ.getDoctorsBySpecialization(name), HttpStatus.OK);
     }

     //B2
     @GetMapping("/without-office")
     public ResponseEntity<List<Doctor>> getDoctorsWithoutOffice(){
        return new ResponseEntity<>(doctorServ.getDoctorsWithoutOffice(), HttpStatus.OK);
     }

}