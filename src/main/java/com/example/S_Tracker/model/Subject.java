package com.example.S_Tracker.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private int totalUnits;
    private String semester;

    @ManyToOne
    @JoinColumn(name = "faculty_id")
    private Faculty faculty; // Remove @JsonIgnore

    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL)
    private List<Progress> progresses;

    public Subject() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getTotalUnits() { return totalUnits; }
    public void setTotalUnits(int totalUnits) { this.totalUnits = totalUnits; }

    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }

    public Faculty getFaculty() { return faculty; }
    public void setFaculty(Faculty faculty) { this.faculty = faculty; }

    public List<Progress> getProgresses() { return progresses; }
    public void setProgresses(List<Progress> progresses) { this.progresses = progresses; }
}
