package com.petbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.petbackend.entity.AdoptionContract;

@Repository
public interface AdoptionContractRepository extends JpaRepository<AdoptionContract, Long> {
	
}