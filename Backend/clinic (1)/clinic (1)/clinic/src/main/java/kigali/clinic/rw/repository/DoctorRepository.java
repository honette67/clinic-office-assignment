package kigali.clinic.rw.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import kigali.clinic.rw.domain.Doctor;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, UUID> {

    List<Doctor> findByLastName(String lastName);
    Optional<Doctor> findByOfficeId(UUID officeId);

    //B2
    List<Doctor> findByOfficeIsNullOrderByLastNameAsc();
    
    //B1
    @Query("""
        SELECT d FROM Doctor d
        JOIN d.specializations s
        WHERE LOWER(s.name) = LOWER(:name)
        """)
    List<Doctor> findBySpecializationName(@Param("name") String name);
}
