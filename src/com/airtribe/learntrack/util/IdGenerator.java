package com.airtribe.learntrack.util;

/**
 * Hands out unique IDs. Every counter is static, so it belongs to the class
 * (not to an object) and keeps counting for as long as the program runs.
 */
public final class IdGenerator {

    private static int studentIdCounter = 0;
    private static int courseIdCounter = 0;
    private static int enrollmentIdCounter = 0;

    // Utility class: nobody should create an IdGenerator object.
    private IdGenerator() {
    }

    public static int getNextStudentId() {
        studentIdCounter++;
        return studentIdCounter;
    }

    public static int getNextCourseId() {
        courseIdCounter++;
        return courseIdCounter;
    }

    public static int getNextEnrollmentId() {
        enrollmentIdCounter++;
        return enrollmentIdCounter;
    }
}
