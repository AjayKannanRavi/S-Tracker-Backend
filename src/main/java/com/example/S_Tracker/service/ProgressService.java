package com.example.S_Tracker.service;

import com.example.S_Tracker.model.Progress;
import com.example.S_Tracker.model.Subject;
import com.example.S_Tracker.repo.ProgressRepository;
import com.example.S_Tracker.repo.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProgressService {

    @Autowired
    private ProgressRepository progressRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    public Progress addProgress(Progress progress) {
        if (progress.getSubject() == null || progress.getSubject().getId() <= 0) {
            throw new RuntimeException("Subject is required for progress");
        }
        Progress savedProgress = progressRepository.save(progress);
        String subjectName = savedProgress.getSubject() != null ? savedProgress.getSubject().getName() : "null";
        System.out.println("Saved progress with subject: " + subjectName + ", ID: " + savedProgress.getId());
        return savedProgress;
    }
    public List<Progress> getProgressBySubject(int subjectId) {
        return progressRepository.findBySubjectId(subjectId);
    }

    public List<Progress> getAllProgress() {
        return progressRepository.findAll(); // Assumes eager loading is set up
    }

    public void deleteProgress(int id) {
        if (!progressRepository.existsById(id)) {
            throw new RuntimeException("Progress not found with ID: " + id);
        }
        progressRepository.deleteById(id);
    }
}