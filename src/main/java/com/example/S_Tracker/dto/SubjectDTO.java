package com.example.S_Tracker.dto;

import com.example.S_Tracker.model.Subject;
import java.util.List;
import java.util.stream.Collectors;

public class SubjectDTO {
    private int id;
    private String name;
    private int totalUnits;
    private String semester;
    private String facultyName;
    private List<Integer> progressUnits;

    public SubjectDTO(Subject subject) {
        this.id = subject.getId();
        this.name = subject.getName();
        this.totalUnits = subject.getTotalUnits();
        this.semester = subject.getSemester();
        this.facultyName = subject.getFaculty() != null ? subject.getFaculty().getName() : "-";
        this.progressUnits = subject.getProgresses() != null ?
                subject.getProgresses().stream()
                        .map(p -> p.getCompletedUnits())
                        .collect(Collectors.toList())
                : null;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getTotalUnits() { return totalUnits; }
    public String getSemester() { return semester; }
    public String getFacultyName() { return facultyName; }
    public List<Integer> getProgressUnits() { return progressUnits; }
}
