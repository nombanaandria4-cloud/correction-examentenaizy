package com.correction.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "note")
public class Note {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_feuille", nullable = false)
    private Feuille feuille;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_correcteur", nullable = false)
    private Correcteur correcteur;
    
    @Column(name = "valeur_note", nullable = false, precision = 5, scale = 2)
    private BigDecimal valeurNote;
    
    // Constructeurs
    public Note() {}
    
    public Note(Feuille feuille, Correcteur correcteur, BigDecimal valeurNote) {
        this.feuille = feuille;
        this.correcteur = correcteur;
        this.valeurNote = valeurNote;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Feuille getFeuille() {
        return feuille;
    }
    
    public void setFeuille(Feuille feuille) {
        this.feuille = feuille;
    }
    
    public Correcteur getCorrecteur() {
        return correcteur;
    }
    
    public void setCorrecteur(Correcteur correcteur) {
        this.correcteur = correcteur;
    }
    
    public BigDecimal getValeurNote() {
        return valeurNote;
    }
    
    public void setValeurNote(BigDecimal valeurNote) {
        this.valeurNote = valeurNote;
    }
    
    // Méthode utilitaire pour convertir en Double
    public Double getValeurNoteAsDouble() {
        return valeurNote != null ? valeurNote.doubleValue() : 0.0;
    }
    
    @Override
    public String toString() {
        return "Note{" +
                "id=" + id +
                ", valeurNote=" + valeurNote +
                ", correcteur=" + (correcteur != null ? correcteur.getNom() : "null") +
                '}';
    }
}
