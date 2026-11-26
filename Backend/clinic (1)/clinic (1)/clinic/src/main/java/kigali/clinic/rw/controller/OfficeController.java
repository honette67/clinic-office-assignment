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

import kigali.clinic.rw.domain.Office;
import kigali.clinic.rw.service.OfficeService;

@RestController
@RequestMapping(value = "/api/office")
public class OfficeController {

    @Autowired
    private OfficeService officeServ;

    @PostMapping(value = "/save")
    public ResponseEntity<Office> saveOffice(@RequestBody Office office) {
        
            return new ResponseEntity<>(officeServ.saveOffice(office), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Office>> getAllOffices() {
        return new ResponseEntity<>(officeServ.getAllOffices(), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Office> getOfficeById(@PathVariable UUID id) {
    
            return new ResponseEntity<>(officeServ.getOfficeById(id), HttpStatus.OK);
    } 
    

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<Office> updateOffice(@PathVariable UUID id, @RequestBody Office office) {

            return new ResponseEntity<>(officeServ.updateOffice(id, office), HttpStatus.OK);
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<String> deleteOffice(@PathVariable UUID id) {
  
            officeServ.deleteOffice(id);
            return new ResponseEntity<>("Office deleted successfully", HttpStatus.OK);
    }

    //C3
    @GetMapping("/busiest")
    public ResponseEntity<String> getBusiestOffice(){
        return new ResponseEntity<>(officeServ.getBusiestOffice(), HttpStatus.OK);
    }
}
