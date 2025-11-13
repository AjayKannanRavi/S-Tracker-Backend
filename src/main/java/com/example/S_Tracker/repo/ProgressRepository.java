package com.example.S_Tracker.repo;

import com.example.S_Tracker.model.Progress;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ProgressRepository extends JpaRepository<Progress, Integer> {
    @EntityGraph(attributePaths = {"subject"})
    List<Progress> findAll();

    @Query("SELECT p FROM Progress p JOIN FETCH p.subject WHERE p.id = :id")
    Progress findByIdWithSubject(int id);

    List<Progress> findBySubjectId(int subjectId);
}