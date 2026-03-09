package com.correction.repository;

import com.correction.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    
    List<Note> findByFeuilleId(Long feuilleId);
    
    Long countByFeuilleId(Long feuilleId);
}
