package kigali.clinic.rw.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import kigali.clinic.rw.domain.Office;
import kigali.clinic.rw.repository.OfficeRepository;

@Service
public class OfficeService {

    @Autowired
    private OfficeRepository officeRepo;

    public Office saveOffice(Office office) {

        if (officeRepo.findByOfficeNumber(office.getOfficeNumber()) != null) {
           throw new ResponseStatusException(
            HttpStatus.CONFLICT,"Office already exists");
        }

        return officeRepo.save(office);

    }

    public List<Office> getAllOffices() {
        return officeRepo.findAll();
    }

    public Office getOfficeById(UUID id) {
        return officeRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,"Office not found with id " + id));
    }

    public Office updateOffice(UUID id, Office officeDetails) {
        Office existing = getOfficeById(id);

        Office sameNumber = officeRepo.findByOfficeNumber (officeDetails.getOfficeNumber());

        if (sameNumber != null && !sameNumber.getId().equals(id)){
            throw new ResponseStatusException (
                HttpStatus.CONFLICT, "Another office already uses that number");
            
        }
        existing.setName(officeDetails.getName());
        existing.setOfficeNumber(officeDetails.getOfficeNumber());

        return officeRepo.save(existing);
    }

    public void deleteOffice(UUID id) {
        if (!officeRepo.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Office not found with id " + id);
        }
        officeRepo.deleteById(id);
    }

    //C3
    public String getBusiestOffice(){
        return officeRepo.rankOfficesByAppointments(PageRequest.of(0,1))
        .stream()
        .findFirst()
        .map(OfficeService::describeRow)
        .orElse("No appointments yet");
    }


    private static String describeRow(Object[] row){
        String name = String.valueOf(row[0]);
        int number = ((Number) row[1]).intValue();
        long total = ((Number) row[2]).longValue();

        return String.format("%s (Office %d) - %d appointments",name, number, total);
    }

}
