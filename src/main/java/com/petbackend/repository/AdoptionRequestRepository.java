package com.petbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.petbackend.entity.AdoptionRequest;



@Repository
public interface AdoptionRequestRepository extends JpaRepository<AdoptionRequest, Long> {
	
}
