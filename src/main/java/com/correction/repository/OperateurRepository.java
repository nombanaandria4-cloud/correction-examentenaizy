package com.correction.repository;

import com.correction.entity.Operateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OperateurRepository extends JpaRepository<Operateur, Long> {
    
    @Query("SELECT CASE WHEN COUNT(o) > 0 THEN true ELSE false END FROM Operateur o WHERE o.code = :code")
    boolean existsByCode(@Param("code") String code);
    
    @Query("SELECT o FROM Operateur o WHERE o.code = :code")
    Operateur findByCode(@Param("code") String code);
}
