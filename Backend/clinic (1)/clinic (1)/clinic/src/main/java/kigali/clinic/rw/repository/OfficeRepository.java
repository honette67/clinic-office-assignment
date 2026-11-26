package kigali.clinic.rw.repository;

import java.awt.print.Pageable;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import kigali.clinic.rw.domain.Office;

@Repository 
public interface OfficeRepository extends JpaRepository<Office, UUID> {
    
    
    List<Office> findByName(String name);
    Office findByOfficeNumber(int officeNumber);
    
    //C3
    @Query("""
          SELECT o.name, o.officeNumber, COUNT(a.id) AS total
          FROM Appointment a
          JOIN a.doctor d
          JOIN d.office o
          GROUP BY o.id, o.name, o.officeNumber
          ORDER BY total DESC  
            """)
    List<Object[]> rankOfficesByAppointments(Pageable pageable);
}
