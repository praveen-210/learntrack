package com.airtribe.learntrack.constants;

/**
 * The numbers the user types in each menu, with a name instead of a "magic number".
 * Reading "case MenuOptions.STUDENT_ADD" is clearer than "case 1".
 */
public final class MenuOptions {

    // Shared by every menu
    public static final int EXIT_OR_BACK = 0;
    public static final int INVALID_OPTION = -1;

    // Main menu
    public static final int MAIN_STUDENTS = 1;
    public static final int MAIN_COURSES = 2;
    public static final int MAIN_ENROLLMENTS = 3;
    public static final int MAIN_POLYMORPHISM_DEMO = 4;

    // Student menu
    public static final int STUDENT_ADD = 1;
    public static final int STUDENT_VIEW_ALL = 2;
    public static final int STUDENT_SEARCH_BY_ID = 3;
    public static final int STUDENT_SEARCH_BY_KEYWORD = 4;
    public static final int STUDENT_UPDATE = 5;
    public static final int STUDENT_DEACTIVATE = 6;

    // Course menu
    public static final int COURSE_ADD = 1;
    public static final int COURSE_VIEW_ALL = 2;
    public static final int COURSE_ACTIVATE = 3;
    public static final int COURSE_DEACTIVATE = 4;

    // Enrollment menu
    public static final int ENROLLMENT_ENROLL = 1;
    public static final int ENROLLMENT_VIEW_FOR_STUDENT = 2;
    public static final int ENROLLMENT_VIEW_ALL = 3;
    public static final int ENROLLMENT_COMPLETE = 4;
    public static final int ENROLLMENT_CANCEL = 5;

    private MenuOptions() {
    }
}
