package com.petstore.entity;

import java.time.LocalDateTime;

public class GroomingService {
    private Long id;
    private String name;
    private String description;
    private Double basePrice;
    private String petSize;
    private Integer estimatedDuration;
    private LocalDateTime createdTime;

    // Getter和Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Double getBasePrice() { return basePrice; }
    public void setBasePrice(Double basePrice) { this.basePrice = basePrice; }
    public String getPetSize() { return petSize; }
    public void setPetSize(String petSize) { this.petSize = petSize; }
    public Integer getEstimatedDuration() { return estimatedDuration; }
    public void setEstimatedDuration(Integer estimatedDuration) { this.estimatedDuration = estimatedDuration; }
    public LocalDateTime getCreatedTime() { return createdTime; }
    public void setCreatedTime(LocalDateTime createdTime) { this.createdTime = createdTime; }
}