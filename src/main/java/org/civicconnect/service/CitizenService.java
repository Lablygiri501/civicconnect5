package org.civicconnect.service;

import org.civicconnect.entity.Citizen;
import org.civicconnect.exception.ResourceNotFoundException;
import org.civicconnect.repository.CitizenRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitizenService {

    private final CitizenRepository citizenRepository;

    public CitizenService(CitizenRepository citizenRepository) {
        this.citizenRepository = citizenRepository;
    }

    public Citizen saveCitizen(Citizen citizen) {
        return citizenRepository.save(citizen);
    }

    public List<Citizen> getAllCitizens() {
        List<Citizen> citizens = citizenRepository.findAll();
        if (citizens.isEmpty()) {
            throw new ResourceNotFoundException("No citizens found");
        }
        return citizens;
    }

    public Citizen getCitizenById(Long id) {
        return citizenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Citizen", "id", id));
    }
}
