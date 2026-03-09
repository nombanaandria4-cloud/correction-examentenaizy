package com.correction.repository;

import com.correction.entity.Candidat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidatRepository extends JpaRepository<Candidat, Long> {
    List<Candidat> findByNomContainingIgnoreCase(String nom);
    boolean existsByNom(String nom);
}
