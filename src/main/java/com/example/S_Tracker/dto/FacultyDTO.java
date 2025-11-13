package com.example.S_Tracker.dto;

import com.example.S_Tracker.model.Faculty;
import com.example.S_Tracker.model.Subject;
import java.util.stream.Collectors;

import java.util.List;


    public class FacultyDTO {
        private int id;
        private String name;
        private String email;
        private String department;
        private List<String> subjects;

        public FacultyDTO(Faculty faculty) {
            this.id = faculty.getId();
            this.name = faculty.getName();
            this.email = faculty.getEmail();
            this.department = faculty.getDepartment();
            this.subjects = faculty.getSubjects() != null
                    ? faculty.getSubjects().stream()
                    .map(Subject::getName)
                    .collect(Collectors.toList())
                    : List.of();
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }

        public List<String> getSubjects() {
            return subjects;
        }

        public void setSubjects(List<String> subjects) {
            this.subjects = subjects;
        }
    }
