package com.petbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.petbackend.entity.Dog;

@Repository
public interface DogRepository extends JpaRepository<Dog, Long> {
	
}