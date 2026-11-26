package kigali.clinic.rw.controller;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import kigali.clinic.rw.domain.Appointment;
import kigali.clinic.rw.domain.AppointmentStatus;
import kigali.clinic.rw.service.AppointmentService;

@RestController
@RequestMapping(value = "/api/appointment")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentServ;


    @PostMapping(value = "/save")
    public ResponseEntity<Appointment> saveAppointment(@RequestBody Appointment appointment) {
        return new ResponseEntity<>(appointmentServ.createAppointment(appointment), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        return new ResponseEntity<>(appointmentServ.getAllAppointments(), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable UUID id) {
            return new ResponseEntity<>(appointmentServ.getAppointmentById(id), HttpStatus.OK);
       
    }

    @GetMapping(value = "/patient/{patientId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByPatient(@PathVariable UUID patientId) {
        return new ResponseEntity<>(appointmentServ.getAppointmentsByPatient(patientId), HttpStatus.OK);
    }

    @GetMapping(value = "/doctor/{doctorId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByDoctor(@PathVariable UUID doctorId) {
        return new ResponseEntity<>(appointmentServ.getAppointmentsByDoctor(doctorId), HttpStatus.OK);
    }

    @PutMapping(value = "/update/{id}")
    public ResponseEntity<Appointment> updateAppointment(
        @PathVariable UUID id, @RequestBody Appointment appointment) {
        
      return new ResponseEntity<>(appointmentServ.updateAppointment(id, appointment), HttpStatus.OK);
    }   

    @DeleteMapping(value = "/delete/{id}")
    public ResponseEntity<String> deleteAppointment(@PathVariable UUID id) {
            appointmentServ.deleteAppointment(id);
            return new ResponseEntity<>("Appointment deleted successfully", HttpStatus.OK);
    }
    @GetMapping("/doctor/{doctorId}/pending")
    public ResponseEntity<List<Appointment>> getPendingAppointmentsByDoctor(
        @PathVariable UUID doctorId){
            return new ResponseEntity<>(appointmentServ.getPastPendingAppointments(),HttpStatus.OK);
        }
    @GetMapping("/past-pending")
    public ResponseEntity<List<Appointment>> getPastPendingAppointments(){
        return new ResponseEntity<>(appointmentServ.getPastPendingAppointments(),HttpStatus.OK);
    }

    @GetMapping("/count-per-doctor")
    public ResponseEntity<List<Object[]>> countAppointmentsPerDoctor(){
        return new ResponseEntity<>(appointmentServ.countAppointmentsPerDoctor(),HttpStatus.OK);
    }

    @GetMapping("/specialization/{specializationId}")
    public ResponseEntity<List<Appointment>> getAppointmentsBySpecialization(
        @PathVariable UUID specializationId){
        
            return new ResponseEntity<>(
                appointmentServ.getAppointmentsBySpecialization(specializationId),HttpStatus.OK);
            
        }
    

    //A2 
    @GetMapping("/by-status")
    public ResponseEntity<List<Appointment>> getAppointmentsByStatus(
        @RequestParam AppointmentStatus status) {
         
       return new ResponseEntity<> (appointmentServ.getAppointmentsByStatus(status), HttpStatus.OK);

     }

     //A3
     @GetMapping ("/between")
     public ResponseEntity<List<Appointment>> getAppointmentsBtween(
        @RequestParam String start,
        @RequestParam String end){
            return new ResponseEntity<>(
                appointmentServ.getAppointmentsBetween(toDate(start), toDate(end)),
                HttpStatus.OK);
     }

     //C1
     @GetMapping("/stats/by-status")
     public ResponseEntity<List<Object[]>> getAppointmentStatsByStatus(){
        return new ResponseEntity<> (appointmentServ.getAppointmentStatsByStatus(), HttpStatus.OK); 

     }

     //C2
     @PatchMapping("/cancel-day")
     public ResponseEntity<String> cancelAppointmentsForDoctorOnDate(
        @RequestParam UUID doctorId,
        @RequestParam String date){

        return new ResponseEntity<>(
            appointmentServ.cancelAppointmentsForDoctorOnDate(doctorId, date),
            HttpStatus.OK);
        }

        private static LocalDate toDate(String raw){
            try{
                return LocalDate.parse(raw.trim());
            } catch (DateTimeParseException e){
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid date. Use YYYY-MM-DD");
            }
        }
     
    
    
    }
    

    

