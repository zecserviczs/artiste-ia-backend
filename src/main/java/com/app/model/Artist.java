package com.app.model;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Entity
@Table(name = "artists")
@Schema(description = "Représente un artiste dans le système")
public class Artist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identifiant unique de l'artiste", example = "1")
    private Long id;
    
    @Column(nullable = false)
    @Schema(description = "Nom de l'artiste", example = "John Doe")
    private String name;
    
    @Column
    @Schema(description = "Genre musical de l'artiste", example = "Pop")
    private String genre;
    
    @Column
    @Schema(description = "Description de l'artiste", example = "Artiste pop talentueux avec une grande audience")
    private String description;
    
    @Column
    @Schema(description = "Nombre de followers", example = "100000")
    private Integer followers;
    
    @Column
    @Schema(description = "Revenus générés", example = "50000.0")
    private Double revenue;
    
    @Column
    @Schema(description = "Statut actif de l'artiste", example = "true")
    private Boolean active;
    
    @Column(name = "created_at")
    @Schema(description = "Date de création")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    @Schema(description = "Date de dernière mise à jour")
    private LocalDateTime updatedAt;
    
    // Constructors
    public Artist() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public Artist(String name, String genre, String description) {
        this();
        this.name = name;
        this.genre = genre;
        this.description = description;
        this.active = true;
        this.followers = 0;
        this.revenue = 0.0;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Integer getFollowers() { return followers; }
    public void setFollowers(Integer followers) { this.followers = followers; }
    
    public Double getRevenue() { return revenue; }
    public void setRevenue(Double revenue) { this.revenue = revenue; }
    
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
