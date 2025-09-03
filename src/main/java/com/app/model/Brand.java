package com.app.model;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Entity
@Table(name = "brands")
@Schema(description = "Représente une marque dans le système")
public class Brand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identifiant unique de la marque", example = "1")
    private Long id;
    
    @Column(nullable = false)
    @Schema(description = "Nom de la marque", example = "Nike")
    private String name;
    
    @Column
    @Schema(description = "Catégorie de la marque", example = "Sport")
    private String category;
    
    @Column
    @Schema(description = "Description de la marque", example = "Marque de sport leader mondial")
    private String description;
    
    @Column
    @Schema(description = "Budget marketing", example = "1000000.0")
    private Double budget;
    
    @Column
    @Schema(description = "Nombre de campagnes", example = "25")
    private Integer campaigns;
    
    @Column
    @Schema(description = "Note de la marque", example = "4.5")
    private Double rating;
    
    @Column
    @Schema(description = "Statut actif de la marque", example = "true")
    private Boolean active;
    
    @Column(name = "created_at")
    @Schema(description = "Date de création")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    @Schema(description = "Date de dernière mise à jour")
    private LocalDateTime updatedAt;
    
    // Constructors
    public Brand() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public Brand(String name, String category, String description) {
        this();
        this.name = name;
        this.category = category;
        this.description = description;
        this.active = true;
        this.budget = 0.0;
        this.campaigns = 0;
        this.rating = 0.0;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Double getBudget() { return budget; }
    public void setBudget(Double budget) { this.budget = budget; }
    
    public Integer getCampaigns() { return campaigns; }
    public void setCampaigns(Integer campaigns) { this.campaigns = campaigns; }
    
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
