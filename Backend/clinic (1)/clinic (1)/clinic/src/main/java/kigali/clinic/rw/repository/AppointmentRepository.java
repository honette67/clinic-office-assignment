package kigali.clinic.rw.repository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import kigali.clinic.rw.domain.Appointment;
import kigali.clinic.rw.domain.AppointmentStatus;


@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {

    List<Appointment> findByPatientId(UUID patientId);
    List<Appointment> findByDoctorId(UUID doctorId);
    List<Appointment> findByDoctorIdAndStatusOrderByAppointmentDateAsc(UUID doctorId, AppointmentStatus status);

    
    //A2
    List<Appointment> findByStatusOrderByAppointmentDateAsc(AppointmentStatus status);
    
    
    //A3
    List<Appointment> findByAppointmentDateBetweenOrderByAppointmentDateAsc(
        LocalDate from, LocalDate to);
    
    //A4
    boolean existsByDoctorIdAndAppointmentDateAndStatusNot(
        UUID doctorId, LocalDate appointmentDate, AppointmentStatus status);
    
    @Query ("""
            SELECT a FROM Appointment a
            WHERE a.status = :status AND a.aapointmentDate < :today
            ORDER BY a.appointmentDate ASC
            """)
    
    List<Appointment> findOverdueByStatus(
        @Param("status") AppointmentStatus status,
        @Param("today") LocalDate today);

    @Query("""
          SELECT a.doctor, COUNT(a.id) AS totalFROM Appointment a
          GROUP BY a.doctor
          ORDER BY total DESC  
         """)
    
    List<Object[]> countAppointmentsPerDoctor();

    @Query("""
         SELECT a FROM Appointment a
         JOIN a.doctor d 
         JOIN d.specializationId
         ORDER BY a.appointmentDate ASC   
    """)
    List<Appointment> findBySpecializationId(@Param("specializationId") UUID specializationId);

    //C1
    @Query("""
          SELECT a.status, COUNT(a) FROM Appointment a
          GROUP BY a.status  
          """)
    List<Object[]> countAppointmentsByStatus();

    //C4
    @Modifying(clearAutomatically = true)
    @Query("""
           UPDATE Appointment a
           SET a.status =  :newStatus
           WHERE a.doctor.id = :doctorId
           AND a.appointmentDate = :day
           AND a.status NOT IN :untouched 
            """)    
    int updateStatusForDoctorOnDay(
        @Param("doctorId") UUID doctorId,
        @Param("day") LocalDate day,
        @Param("newStatus") AppointmentStatus newStatus,
        @Param("untouched") Collection<AppointmentStatus> untouched);
    

}

 
