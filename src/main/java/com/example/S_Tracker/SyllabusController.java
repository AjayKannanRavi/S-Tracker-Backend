package com.example.S_Tracker;

import com.example.S_Tracker.dto.ProgressDTO;
import com.example.S_Tracker.dto.ProgressRequestDTO;
import com.example.S_Tracker.dto.SubjectDTO;
import com.example.S_Tracker.model.Faculty;
import com.example.S_Tracker.model.Subject;
import com.example.S_Tracker.dto.FacultyDTO;
import com.example.S_Tracker.model.Progress;
import com.example.S_Tracker.repo.SubjectRepository;
import com.example.S_Tracker.service.FacultyService;
import com.example.S_Tracker.service.SubjectService;
import com.example.S_Tracker.service.ProgressService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class SyllabusController {

    @Autowired
    private FacultyService facultyService;
    @Autowired
    private SubjectService subjectService;
    @Autowired
    private ProgressService progressService;

    @Autowired
    private SubjectRepository subjectRepository;

    // Faculty APIs
    @PostMapping("/faculty")
    public Faculty addFaculty(@RequestBody Faculty faculty) {
        return facultyService.addFaculty(faculty);
    }

    @GetMapping("/faculty")
    public List<FacultyDTO> getAllFaculty() {
        List<Faculty> faculties = facultyService.getAllFaculty();
        return faculties.stream().map(FacultyDTO::new).collect(Collectors.toList());
    }

    @GetMapping("/faculty/search")
    public List<FacultyDTO> searchFaculty(@RequestParam(required = false) String query) {
        List<Faculty> faculties = facultyService.getAllFaculty();
        if (query != null && !query.isEmpty()) {
            query = query.toLowerCase();
            String finalQuery = query;
            faculties = faculties.stream()
                    .filter(f -> f.getName().toLowerCase().contains(finalQuery) ||
                            f.getEmail().toLowerCase().contains(finalQuery) ||
                            f.getDepartment().toLowerCase().contains(finalQuery) ||
                            String.valueOf(f.getId()).contains(finalQuery) ||
                            (f.getSubjects() != null && f.getSubjects().stream()
                                    .map(Subject::getName)
                                    .anyMatch(subjectName -> subjectName.toLowerCase().contains(finalQuery))))
                    .collect(Collectors.toList());
        }
        return faculties.stream().map(FacultyDTO::new).collect(Collectors.toList());
    }

    @GetMapping("/subject/search")
    public List<SubjectDTO> searchSubject(@RequestParam(required = false) String query) {
        List<Subject> subjects = subjectService.getAllSubjects();
        if (query != null && !query.isEmpty()) {
            query = query.toLowerCase();
            String finalQuery = query;
            subjects = subjects.stream()
                    .filter(s -> String.valueOf(s.getId()).contains(finalQuery) ||
                            s.getName().toLowerCase().contains(finalQuery) ||
                            String.valueOf(s.getTotalUnits()).contains(finalQuery) ||
                            s.getSemester().toLowerCase().contains(finalQuery) ||
                            (s.getFaculty() != null && s.getFaculty().getName().toLowerCase().contains(finalQuery)) ||
                            (s.getProgresses() != null && s.getProgresses().stream()
                                    .map(p -> String.valueOf(p.getCompletedUnits()))
                                    .anyMatch(progress -> progress.contains(finalQuery))))
                    .collect(Collectors.toList());
        }
        return subjects.stream().map(SubjectDTO::new).collect(Collectors.toList());
    }

    @GetMapping("/progress/search")
    public List<ProgressDTO> searchProgress(@RequestParam(required = false) String query) {
        List<Progress> progressList = progressService.getAllProgress();
        if (query != null && !query.isEmpty()) {
            query = query.toLowerCase();
            String finalQuery = query;
            progressList = progressList.stream()
                    .filter(p -> String.valueOf(p.getId()).contains(finalQuery) ||
                            String.valueOf(p.getCompletedUnits()).contains(finalQuery) ||
                            p.getLastUpdated().toString().contains(finalQuery) ||
                            p.getExpectedCompletionDate().toString().contains(finalQuery) ||
                            (p.getSubject() != null && p.getSubject().getName().toLowerCase().contains(finalQuery)))
                    .collect(Collectors.toList());
        }
        return progressList.stream().map(ProgressDTO::new).collect(Collectors.toList());
    }

    // Subject APIs
    @PostMapping("/subject")
    public Subject addSubject(@RequestBody Subject subject) {
        return subjectService.addSubject(subject);
    }

    @GetMapping("/subject")
    public List<SubjectDTO> getAllSubjects() {
        return subjectService.getAllSubjects()
                .stream()
                .map(SubjectDTO::new)
                .collect(Collectors.toList());
    }

    @GetMapping("/subject/faculty/{facultyId}")
    public List<SubjectDTO> getSubjectsByFaculty(@PathVariable int facultyId) {
        return subjectService.getSubjectsByFaculty(facultyId)
                .stream()
                .map(SubjectDTO::new)
                .collect(Collectors.toList());
    }

    @PostMapping("/progress")
    public ResponseEntity<?> addProgress(@RequestBody ProgressRequestDTO request) {
        System.out.println("Received request: " + request); // Debug
        try {
            Progress progress = new Progress();
            progress.setCompletedUnits(request.getCompletedUnits());
            progress.setLastUpdated(LocalDate.parse(request.getLastUpdated())); // Parse string to LocalDate
            progress.setExpectedCompletionDate(LocalDate.parse(request.getExpectedCompletionDate()));

            Subject subject = subjectRepository.findById(request.getSubjectId())
                    .orElseThrow(() -> new RuntimeException("Subject not found with ID: " + request.getSubjectId()));
            progress.setSubject(subject);

            Progress savedProgress = progressService.addProgress(progress);
            System.out.println("Saved progress ID: " + savedProgress.getId());
            return ResponseEntity.ok(new ProgressDTO(savedProgress));
        } catch (RuntimeException e) {
            System.out.println("RuntimeException: " + e.getMessage()); // Debug
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/progress")
    public List<ProgressDTO> getAllProgress() {
        return progressService.getAllProgress().stream()
                .map(ProgressDTO::new)
                .collect(Collectors.toList());
    }

    @GetMapping("/progress/subject/{subjectId}")
    public List<ProgressDTO> getProgressBySubject(@PathVariable int subjectId) {
        return progressService.getProgressBySubject(subjectId).stream()
                .map(ProgressDTO::new)
                .collect(Collectors.toList());
    }
    @DeleteMapping("/faculty/{id}")
    public ResponseEntity<String> deleteFaculty(@PathVariable int id) {
        try {
            facultyService.deleteFaculty(id);
            return ResponseEntity.ok("Faculty deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
    @DeleteMapping("/subject/{id}")
    public ResponseEntity<String> deleteSubject(@PathVariable int id) {
        try {
            subjectService.deleteSubject(id);
            return ResponseEntity.ok("Subject deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
    @DeleteMapping("/progress/{id}")
    public ResponseEntity<String> deleteProgress(@PathVariable int id) {
        try {
            progressService.deleteProgress(id);
            return ResponseEntity.ok("Progress deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}