package kigali.clinic.rw.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import kigali.clinic.rw.domain.Doctor;
import kigali.clinic.rw.domain.Specialization;
import kigali.clinic.rw.service.DoctorSpecializationService;

@RestController
@RequestMapping(value = "/api/doctor-specialization")
public class DoctorSpecializationController {

   private final DoctorSpecializationService service;

   public DoctorSpecializationController(DoctorSpecializationService service) {
        this.service = service;
    }

    @PostMapping(value = "/save")
    public Doctor assignSpecialization(
        @RequestParam UUID doctorId,
        @RequestParam UUID specializationId){
        
        return service.assign(doctorId, specializationId);
        }
    
    @GetMapping("/doctor/{doctorId}")
    public List<Specialization> getSpecializationsOfDoctor(@PathVariable UUID doctorId){
        return service.getSpecializationsOfDoctor(doctorId);
    }

    @DeleteMapping("/remove")
    public Doctor removeSpecialization(
        @RequestParam UUID doctorId,
        @RequestParam UUID specializationId){

            return service.remove(doctorId, specializationId);
        }


}

