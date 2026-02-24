package com.petbackend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class AdoptionContract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long dogId;
    private String contractDate;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getDogId() {
		return dogId;
	}
	public void setDogId(Long dogId) {
		this.dogId = dogId;
	}
	public String getContractDate() {
		return contractDate;
	}
	public void setContractDate(String contractDate) {
		this.contractDate = contractDate;
	}
	public AdoptionContract(Long id, Long userId, Long dogId, String contractDate) {
		super();
		this.id = id;
		this.userId = userId;
		this.dogId = dogId;
		this.contractDate = contractDate;
	}
	@Override
	public String toString() {
		return "AdoptionContract [id=" + id + ", userId=" + userId + ", dogId=" + dogId + ", contractDate="
				+ contractDate + "]";
	}
	public AdoptionContract() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}