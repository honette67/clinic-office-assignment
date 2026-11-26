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
import org.springframework.web.bind.annotation.RestController;

import kigali.clinic.rw.domain.Specialization;
import kigali.clinic.rw.service.SpecializationService;

@RestController
@RequestMapping(value = "/api/specialization")
public class SpecializationController {

    @Autowired
    private SpecializationService specializationServ;

    @PostMapping(value = "/save")
    public ResponseEntity<Specialization>saveSpecialization(
        @RequestBody Specialization specialization){


        return new ResponseEntity<>(
            specializationServ.createSpecialization(specialization), 
            HttpStatus.CREATED);
        }

    @GetMapping
    public ResponseEntity<List<Specialization>> getAllSpecializations() {
        return new ResponseEntity<>(specializationServ.getAllSpecializations(), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getSpecializationById(@PathVariable UUID id) {
        return ResponseEntity.ok(specializationServ.getSpecializationById(id));
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<Specialization> updateSpecialization(
        @PathVariable UUID id, 
        @RequestBody Specialization specialization) {

            return new ResponseEntity<>(
                specializationServ.updateSpecialization(id, specialization),
                 HttpStatus.OK);
        
        }
    

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<String> deleteSpecialization(@PathVariable UUID id) {
       
            specializationServ.deleteSpecialization(id);
            return new ResponseEntity<>("Specialization deleted successfully", HttpStatus.OK);
        
    }

   //B3
   @GetMapping("/unused")
   public ResponseEntity<List<Specialization>> getUnusedSpecializations(){

    return new ResponseEntity<>(specializationServ.getUnusedSpecializations(),HttpStatus.OK);
    
   }
}
