package com.airtribe.learntrack.constants;

/**
 * Text and values used in many places. Keeping them here means each one is
 * written once and can be changed in one place.
 */
public final class AppConstants {

    public static final String APP_TITLE = "LearnTrack - Student & Course Manager";
    public static final String BANNER_LINE = "=====================================";

    public static final String STATUS_ACTIVE = "ACTIVE";
    public static final String STATUS_INACTIVE = "INACTIVE";

    /** Shown instead of an empty optional value (email, description). */
    public static final String NOT_PROVIDED = "-";

    public static final String ERROR_PREFIX = "  ! ";
    public static final String MSG_INVALID_OPTION =
            "Invalid option. Please choose a number from the menu.";
    public static final String MSG_GOODBYE = "Thanks for using LearnTrack. Goodbye!";

    private AppConstants() {
    }
}
