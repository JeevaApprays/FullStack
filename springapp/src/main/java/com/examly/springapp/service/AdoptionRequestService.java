package com.examly.springapp.service;

import com.examly.springapp.model.AdoptionRequest;
import com.examly.springapp.model.Pet;
import com.examly.springapp.repository.AdoptionRequestRepository;
import com.examly.springapp.repository.PetRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AdoptionRequestService {
    private final AdoptionRequestRepository reqRepo;
    private final PetRepository petRepo;
    public AdoptionRequestService(AdoptionRequestRepository r, PetRepository p){
        this.reqRepo = r; this.petRepo = p;
    }

    public AdoptionRequest createAdoptionRequest(AdoptionRequest req) {
        Pet pet = petRepo.findById(req.getPetId())
            .orElseThrow(() -> new IllegalArgumentException("Pet is not available for adoption"));
        if (!"Available".equals(pet.getAdoptionStatus())) {
            throw new IllegalArgumentException("Pet is not available for adoption");
        }
        pet.setAdoptionStatus("Pending");
        petRepo.save(pet);
        req.setStatus("Pending");
        req.setSubmissionDate(LocalDateTime.now());
        return reqRepo.save(req);
    }

    public List<AdoptionRequest> getAllAdoptionRequests() {
        return reqRepo.findAll();
    }
}
