package com.example.S_Tracker.dto;

public class ProgressRequestDTO {
    private int completedUnits;
    private String lastUpdated;
    private String expectedCompletionDate;
    private int subjectId;

    // Getters and Setters
    public int getCompletedUnits() { return completedUnits; }
    public void setCompletedUnits(int completedUnits) { this.completedUnits = completedUnits; }

    public String getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(String lastUpdated) { this.lastUpdated = lastUpdated; }

    public String getExpectedCompletionDate() { return expectedCompletionDate; }
    public void setExpectedCompletionDate(String expectedCompletionDate) { this.expectedCompletionDate = expectedCompletionDate; }

    public int getSubjectId() { return subjectId; }
    public void setSubjectId(int subjectId) { this.subjectId = subjectId; }
}