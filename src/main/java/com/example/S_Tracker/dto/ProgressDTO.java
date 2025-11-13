package com.example.S_Tracker.dto;

import com.example.S_Tracker.model.Progress;

public class ProgressDTO {
    private int id;
    private int completedUnits;
    private String lastUpdated;
    private String expectedCompletionDate;
    private String subjectName;

    public ProgressDTO(Progress progress) {
        this.id = progress.getId();
        this.completedUnits = progress.getCompletedUnits();
        this.lastUpdated = progress.getLastUpdated() != null ? progress.getLastUpdated().toString() : "";
        this.expectedCompletionDate = progress.getExpectedCompletionDate() != null
                ? progress.getExpectedCompletionDate().toString() : "";
        this.subjectName = progress.getSubject() != null ? progress.getSubject().getName() : "-";
    }

    // Getters
    public int getId() { return id; }
    public int getCompletedUnits() { return completedUnits; }
    public String getLastUpdated() { return lastUpdated; }
    public String getExpectedCompletionDate() { return expectedCompletionDate; }
    public String getSubjectName() { return subjectName; }


    public void setId(int id) { this.id = id; }
    public void setCompletedUnits(int completedUnits) { this.completedUnits = completedUnits; }
    public void setLastUpdated(String lastUpdated) { this.lastUpdated = lastUpdated; }
    public void setExpectedCompletionDate(String expectedCompletionDate) { this.expectedCompletionDate = expectedCompletionDate; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
}