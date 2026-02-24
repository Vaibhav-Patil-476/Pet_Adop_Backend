package com.petbackend.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petbackend.entity.Dog;
import com.petbackend.repository.AdoptionContractRepository;
import com.petbackend.repository.AdoptionRequestRepository;
import com.petbackend.repository.DogRepository;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired private DogRepository dogRepo;
    @Autowired private AdoptionRequestRepository requestRepo;
    @Autowired private AdoptionContractRepository contractRepo;

   
    @GetMapping("/stats")
    public Map<String, Long> getStats() {

        Map<String, Long> stats = new HashMap<>();

        stats.put("totalDogs", dogRepo.count());

        stats.put("adoptedDogs",
                dogRepo.findAll()
                       .stream()
                       .filter(Dog::isAdopted)
                       .count());

        stats.put("pendingRequests",
                requestRepo.findAll()
                        .stream()
                        .filter(r -> "PENDING".equals(r.getStatus()))
                        .count());

        stats.put("totalContracts", contractRepo.count());

        return stats;
    }
    }
