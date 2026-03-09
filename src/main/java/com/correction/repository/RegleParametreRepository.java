package com.correction.repository;

import com.correction.entity.RegleParametre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RegleParametreRepository extends JpaRepository<RegleParametre, Long> {
    
    List<RegleParametre> findByMatiereId(Long matiereId);
    
    @Query("SELECT r FROM RegleParametre r LEFT JOIN FETCH r.matiere LEFT JOIN FETCH r.operateur LEFT JOIN FETCH r.resolution WHERE r.matiere.id = :matiereId")
    List<RegleParametre> findByMatiereIdWithDetails(@Param("matiereId") Long matiereId);
    
    @Query("SELECT r FROM RegleParametre r LEFT JOIN FETCH r.matiere LEFT JOIN FETCH r.operateur LEFT JOIN FETCH r.resolution")
    List<RegleParametre> findAllWithDetails();
}
