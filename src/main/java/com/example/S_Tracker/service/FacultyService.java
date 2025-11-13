package com.example.S_Tracker.service;


import com.example.S_Tracker.model.Faculty;
import com.example.S_Tracker.model.Subject;
import com.example.S_Tracker.repo.FacultyRepository;
import com.example.S_Tracker.repo.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FacultyService {
    @Autowired
    private FacultyRepository facultyRepository;

    @Autowired
    private SubjectRepository  subjectRepository;

    public Faculty addFaculty(Faculty faculty) {
        return facultyRepository.save(faculty);
    }

    public List<Faculty> getAllFaculty() {
        return facultyRepository.findAll();
    }
    public void deleteFaculty(int id) {
        if (!facultyRepository.existsById(id)) {
            throw new RuntimeException("Faculty not found with ID: " + id);
        }
        // Delete all subjects associated with this faculty
        List<Subject> subjects = subjectRepository.findByFacultyId(id);
        for (Subject subject : subjects) {
            subjectRepository.delete(subject); // This will also trigger progress deletion if cascaded
        }
        facultyRepository.deleteById(id);
    }
}
