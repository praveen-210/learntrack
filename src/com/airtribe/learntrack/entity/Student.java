package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.constants.AppConstants;

/**
 * A learner. Inherits id, name and email from Person and adds batch + active.
 */
public class Student extends Person {

    private String batch;
    private boolean active;

    public Student() {
        super();
        this.active = true;
    }

    /** Overloaded constructor: a student without an email address. */
    public Student(int id, String firstName, String lastName, String batch) {
        this(id, firstName, lastName, "", batch);
    }

    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName() {
        return "Student " + getFullName() + " (batch " + batch + ")";
    }

    @Override
    public String toString() {
        String emailText = getEmail() == null || getEmail().isEmpty() ? AppConstants.NOT_PROVIDED : getEmail();
        return "[ID " + getId() + "] " + getFullName()
                + " | Email: " + emailText
                + " | Batch: " + batch
                + " | " + (active ? AppConstants.STATUS_ACTIVE : AppConstants.STATUS_INACTIVE);
    }
}
