package com.petbackend.controller;


import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petbackend.entity.AdoptionContract;
import com.petbackend.entity.AdoptionRequest;
import com.petbackend.entity.Dog;
import com.petbackend.repository.AdoptionContractRepository;
import com.petbackend.repository.AdoptionRequestRepository;
import com.petbackend.repository.DogRepository;

@RestController
@RequestMapping("/api/adoptions")
@CrossOrigin(origins = "*")
public class AdoptionController {

    @Autowired private AdoptionRequestRepository requestRepo;
    @Autowired private AdoptionContractRepository contractRepo;
    @Autowired private DogRepository
    dogRepo;

    @PostMapping("/request")
    public AdoptionRequest request(@RequestBody AdoptionRequest request) {
        request.setStatus("PENDING");
        return requestRepo.save(request);
    }

    @GetMapping("/requests")
    public List<AdoptionRequest> getAllRequests() {
        return requestRepo.findAll();
    }

    @PutMapping("/approve/{id}")
    public String approve(@PathVariable Long id) {

        AdoptionRequest req = requestRepo.findById(id).get();
        req.setStatus("APPROVED");
        requestRepo.save(req);

        Dog dog = dogRepo.findById(req.getDogId()).get();
        dog.setAdopted(true);
        dogRepo.save(dog);

        AdoptionContract contract = new AdoptionContract();
        contract.setDogId(req.getDogId());
        contract.setUserId(req.getUserId());
        contract.setContractDate(LocalDate.now().toString());

        contractRepo.save(contract);

        return "Approved";
    }
}
