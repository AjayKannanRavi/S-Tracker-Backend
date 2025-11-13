package com.example.S_Tracker.service;

import com.example.S_Tracker.model.Progress;
import com.example.S_Tracker.model.Subject;
import com.example.S_Tracker.model.Faculty;
import com.example.S_Tracker.repo.ProgressRepository;
import com.example.S_Tracker.repo.SubjectRepository;
import com.example.S_Tracker.repo.FacultyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private FacultyRepository facultyRepository;

    @Autowired
    private ProgressRepository progressRepository;

    public Subject addSubject(Subject subject) {
        if (subject.getFaculty() != null && subject.getFaculty().getId() != 0) {
            Faculty faculty = facultyRepository.findById(subject.getFaculty().getId())
                    .orElseThrow(() -> new RuntimeException("Faculty not found"));
            subject.setFaculty(faculty);
        }
        return subjectRepository.save(subject);
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    public List<Subject> getSubjectsByFaculty(int facultyId) {
        return subjectRepository.findByFacultyId(facultyId);
    }
    public void deleteSubject(int id) {
        if (!subjectRepository.existsById(id)) {
            throw new RuntimeException("Subject not found with ID: " + id);
        }
        // Delete all progress associated with this subject
        List<Progress> progressList = progressRepository.findBySubjectId(id);
        for (Progress progress : progressList) {
            progressRepository.delete(progress);
        }
        subjectRepository.deleteById(id);
    }
}
