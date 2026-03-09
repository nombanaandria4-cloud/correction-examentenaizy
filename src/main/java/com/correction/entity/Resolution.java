package com.correction.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "resolution")
public class Resolution {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nom", nullable = false, unique = true, length = 50)
    private String nom;
    
    @Column(name = "description", length = 200)
    private String description;
    
    public Resolution() {}
    
    public Resolution(String nom, String description) {
        this.nom = nom;
        this.description = description;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
