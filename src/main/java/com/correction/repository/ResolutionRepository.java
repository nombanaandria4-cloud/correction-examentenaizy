package com.correction.repository;

import com.correction.entity.Resolution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ResolutionRepository extends JpaRepository<Resolution, Long> {
    
    @Query("SELECT CASE WHEN COUNT(r) > 0 THEN true ELSE false END FROM Resolution r WHERE r.nom = :nom")
    boolean existsByNom(@Param("nom") String nom);
    
    @Query("SELECT r FROM Resolution r WHERE r.nom = :nom")
    Resolution findByNom(@Param("nom") String nom);
}
