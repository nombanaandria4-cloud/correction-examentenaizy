package com.correction.repository;

import com.correction.entity.Feuille;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FeuilleRepository extends JpaRepository<Feuille, Long> {
    
    // Trouver une feuille par candidat et matière
    @Query("SELECT f FROM Feuille f WHERE f.candidat.id = :candidatId AND f.matiere.id = :matiereId")
    Feuille findByCandidatIdAndMatiereId(@Param("candidatId") Long candidatId, @Param("matiereId") Long matiereId);
    
    // Vérifier si un candidat a des feuilles
    boolean existsByCandidatId(Long candidatId);
    
    // Vérifier si une matière a des feuilles
    boolean existsByMatiereId(Long matiereId);
    
    // Trouver toutes les feuilles d'un candidat
    List<Feuille> findByCandidatId(Long candidatId);
    
    // Trouver toutes les feuilles d'une matière
    List<Feuille> findByMatiereId(Long matiereId);
}
