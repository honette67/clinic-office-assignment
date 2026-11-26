package kigali.clinic.rw.service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import kigali.clinic.rw.domain.Appointment;
import kigali.clinic.rw.domain.AppointmentStatus;
import kigali.clinic.rw.domain.Doctor;
import kigali.clinic.rw.domain.Patient;
import kigali.clinic.rw.repository.AppointmentRepository;
import kigali.clinic.rw.repository.DoctorRepository;
import kigali.clinic.rw.repository.PatientRepository;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepo;

    @Autowired
    private PatientRepository patientRepo;

    @Autowired
    private DoctorRepository doctorRepo;

    //A4
    public Appointment createAppointment(Appointment appointment) {
        if (appointment.getDoctor() == null || appointment.getDoctor().getId() == null) {
            throw badRequest("Doctor is required");
        }
        if (appointment.getAppointmentDate() == null) {
            throw badRequest("Appointment date is required");
        }
        resolvePatientAndDoctor(appointment);
        
        boolean slotTaken = appointmentRepo.existsByDoctorIdAndAppointmentDateAndStatusNot(
            appointment.getDoctor().getId(),
            appointment.getAppointmentDate(),
            AppointmentStatus.CANCELLED);
        
        if (slotTaken){
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Doctor is already booked on that date");
            
        }

        if (appointment.getStatus() == null){
            appointment.setStatus(AppointmentStatus.SCHEDULED);
        }

        return appointmentRepo.save(appointment);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepo.findAll();
    }

    public Appointment getAppointmentById(UUID id) {
        return appointmentRepo.findById(id)
                .orElseThrow(() ->  new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found with id " + id));
    }

    public List<Appointment> getAppointmentsByPatient(UUID patientId) {
        return appointmentRepo.findByPatientId(patientId);
    }

    public List<Appointment> getAppointmentsByDoctor(UUID doctorId) {
        return appointmentRepo.findByDoctorId(doctorId);
    }

    public Appointment updateAppointment(UUID id, Appointment appointmentDetails) {
        Appointment existing = getAppointmentById(id);

        existing.setAppointmentDate(appointmentDetails.getAppointmentDate());
        existing.setReason(appointmentDetails.getReason());
        existing.setStatus(appointmentDetails.getStatus());

        resolvePatientAndDoctor(appointmentDetails);
        if (appointmentDetails.getPatient() != null) {
            existing.setPatient(appointmentDetails.getPatient());
        }
        if (appointmentDetails.getDoctor() != null) {
            existing.setDoctor(appointmentDetails.getDoctor());
        }

        return appointmentRepo.save(existing);
    }

    public void deleteAppointment(UUID id) {
        if (!appointmentRepo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found with id " + id);
        }
        appointmentRepo.deleteById(id);
    }

    public List<Appointment> getPendingAppointmentsByDoctor(UUID doctorId){
        return appointmentRepo.findByDoctorIdAndStatusOrderByAppointmentDateAsc(
            doctorId, AppointmentStatus.SCHEDULED);
        
    }

    public List<Appointment> getPastPendingAppointments(){
        return appointmentRepo.findOverdueByStatus(AppointmentStatus.SCHEDULED, LocalDate.now());

    }

    public List<Object[]> countAppointmentsPerDoctor(){
        return appointmentRepo.countAppointmentsPerDoctor();
    }

    public List<Appointment> getAppointmentsBySpecialization(UUID specializationId){
     return appointmentRepo.findBySpecializationId(specializationId);
    
    }

    //A2
    public List<Appointment> getAppointmentsByStatus(AppointmentStatus status){
        return appointmentRepo.findByStatusOrderByAppointmentDateAsc(status);
    }

    //A3
    public List<Appointment> getAppointmentsBetween(LocalDate from, LocalDate to){
        if (from.isAfter(to)){
            throw badRequest("Start date must be before or equal to end date");
        }
        return appointmentRepo.findByAppointmentDateBetweenOrderByAppointmentDateAsc( from, to);

    }

    //C1
    public List<Object[]> getAppointmentStatsByStatus(){
        return appointmentRepo.countAppointmentsByStatus();

    }

    //C4
    @Transactional
    public String cancelAppointmentsForDoctorOnDate(UUID doctorId, String date){
      int changed = appointmentRepo.updateStatusForDoctorOnDay(
        doctorId,
        parseDate(date),
        AppointmentStatus.CANCELLED,
        Set.of(AppointmentStatus.COMPLETED,AppointmentStatus.CANCELLED));
        
        return changed +"appointments cancelled";
       
    }

    private void resolvePatientAndDoctor(Appointment appointment){
        Patient patient = appointment.getPatient();
        if(patient != null && patient.getId() != null){
            appointment.setPatient(patientRepo.findById(patient.getId())
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "The patient with that id does not exist")));      
        }

        Doctor doctor = appointment.getDoctor();
        if(doctor != null && doctor.getId() != null){
            appointment.setDoctor(doctorRepo.findById(doctor.getId())
              .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "The doctor with that id does not exist")));
              
        }
    }

    private LocalDate parseDate(String raw){
        if(raw == null || raw.isBlank()){
            throw badRequest("Date is require. Use format YYYY-MM-DD");
        }
        try {
            return LocalDate.parse(raw.trim());
        } catch (DateTimeParseException e) {
            throw badRequest("Invalid date format. Use YYYY-MM-DD");
        }
    }



    private ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
