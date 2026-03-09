package com.correction.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "regle_parametre")
public class RegleParametre {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_matiere", nullable = false)
    private Matiere matiere;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_operateur", nullable = false)
    private Operateur operateur;
    
    @Column(name = "seuil")
    private Double seuil;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_resolution", nullable = false)
    private Resolution resolution;
    
    public RegleParametre() {}
    
    public RegleParametre(Matiere matiere, Operateur operateur, Double seuil, Resolution resolution) {
        this.matiere = matiere;
        this.operateur = operateur;
        this.seuil = seuil;
        this.resolution = resolution;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Matiere getMatiere() { return matiere; }
    public void setMatiere(Matiere matiere) { this.matiere = matiere; }
    
    public Operateur getOperateur() { return operateur; }
    public void setOperateur(Operateur operateur) { this.operateur = operateur; }
    
    public Double getSeuil() { return seuil; }
    public void setSeuil(Double seuil) { this.seuil = seuil; }
    
    public Resolution getResolution() { return resolution; }
    public void setResolution(Resolution resolution) { this.resolution = resolution; }
}
