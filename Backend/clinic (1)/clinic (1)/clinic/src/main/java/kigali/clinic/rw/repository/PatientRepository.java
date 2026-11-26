package kigali.clinic.rw.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import kigali.clinic.rw.domain.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {

    List<Patient> findByLastName(String lastName);

    //A1
    List<Patient> findByLastNameIgnoreCaseOrderByFirstNameAsc (String lastName);

    //B4
    @Query("""
          SELECT DISTINCT p FROM Patient p
          JOIN p.appointments a
          WHERE a.doctor.id = :doctorId  
            """)
    List<Patient> findByDoctorId (@Param("doctorId") UUID doctorId);

    //C2
    @Query("""
           SELECT p FROM Patient p
           JOIN p.appointments a
           GROUP BY p
           HAVING COUNT(a.id) >= :minVisits
           ORDER BY COUNT(a.id) DESC
            """)
    List<Patient> findFrequentVisitors(@Param("minVisits") long minVisits);
}
   