package com.petbackend.entity;

import jakarta.persistence.*;

@Entity
public class AdoptionRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long dogId;
    private String status;

    // ✅ ADD THESE GETTERS & SETTERS

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getDogId() {
        return dogId;
    }

    public String getStatus() {   // 🔥 THIS WAS MISSING
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setDogId(Long dogId) {
        this.dogId = dogId;
    }
}