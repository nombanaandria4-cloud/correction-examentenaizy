package com.correction.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "feuille")
public class Feuille {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_candidat", nullable = false)
    private Candidat candidat;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_matiere", nullable = false)
    private Matiere matiere;
    
    @OneToMany(mappedBy = "feuille", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Note> notes;
    
    // Constructeurs
    public Feuille() {}
    
    public Feuille(Candidat candidat, Matiere matiere) {
        this.candidat = candidat;
        this.matiere = matiere;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Candidat getCandidat() {
        return candidat;
    }
    
    public void setCandidat(Candidat candidat) {
        this.candidat = candidat;
    }
    
    public Matiere getMatiere() {
        return matiere;
    }
    
    public void setMatiere(Matiere matiere) {
        this.matiere = matiere;
    }
    
    public List<Note> getNotes() {
        return notes;
    }
    
    public void setNotes(List<Note> notes) {
        this.notes = notes;
    }
    
    @Override
    public String toString() {
        return "Feuille{" +
                "id=" + id +
                ", candidat=" + (candidat != null ? candidat.getNom() : "null") +
                ", matiere=" + (matiere != null ? matiere.getNom() : "null") +
                '}';
    }
}
