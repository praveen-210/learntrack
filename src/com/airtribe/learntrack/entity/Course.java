package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.constants.AppConstants;

public class Course {

    private int id;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private boolean active;

    public Course() {
        this.active = true;
    }

    public Course(int id, String courseName, String description, int durationInWeeks) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = true;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    public void setDurationInWeeks(int durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        String descriptionText = description == null || description.isEmpty() ? AppConstants.NOT_PROVIDED : description;
        return "[ID " + id + "] " + courseName
                + " | " + durationInWeeks + " weeks"
                + " | " + descriptionText
                + " | " + (active ? AppConstants.STATUS_ACTIVE : AppConstants.STATUS_INACTIVE);
    }
}
