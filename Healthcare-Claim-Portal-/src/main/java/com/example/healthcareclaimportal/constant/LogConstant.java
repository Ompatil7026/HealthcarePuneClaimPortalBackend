package com.example.healthcareclaimportal.constant;

public class LogConstant {

    private LogConstant() {
        throw new IllegalStateException("Utility class");
    }

    // Log file details
    public static final String LOG_FILE_NAME = "app.log";
    public static final String LOG_DIRECTORY = "logs/";
    public static final String LOG_FILE_PATH = LOG_DIRECTORY + LOG_FILE_NAME;

    // API Endpoints for logs
    public static final String BASE_URL = "/api/logs";
    public static final String VIEW_LOGS = BASE_URL + "/view";
    public static final String DOWNLOAD_LOGS = BASE_URL + "/download";
    public static final String CLEAR_LOGS = BASE_URL + "/clear";

    // Log messages
    public static final String LOG_NOT_FOUND = "Log file not found.";
    public static final String LOG_CLEARED_SUCCESS = "All logs cleared successfully.";
    public static final String LOG_DOWNLOAD_SUCCESS = "Log file downloaded successfully.";

    public static final String BAD_REQUEST ="Bad request: {}";
    public static final String CONFLICT ="Conflict: {}";
    public static final String INTERNAL_SERVER="Internal server error";

    //AUTH / USER REGISTRATION LOGS
    public static final String REGISTER_ENDPOINT_CALLED = "Register endpoint called for email: {}";
    public static final String REGISTER_REQUEST = "Register request for email: {}";
    public static final String USER_REGISTERED = "User registered successfully, id: {}";

    //LOGIN / LOGOUT LOGS
    public static final String LOGIN_ENDPOINT_CALLED = "Login endpoint called for: {}";
    public static final String LOGIN_ATTEMPT = "Login attempt for: {}";
    public static final String LOGOUT_TOKEN = "Logging out token: {}";

    //JWT / TOKEN LOGS
    public static final String BLACKLISTED_TOKEN_REJECTED = "Rejected blacklisted token: {}";
    public static final String TOKEN_KEY_EXTRACTION_ERROR = "Unable to extract key bytes";

    //LOG FILE ACTIONS
    public static final String LOG_FILE_NOT_FOUND = "Log file not found at specified path.";
    public static final String LOG_FILE_READING = "Reading log file: {}";
    public static final String LOG_FILE_DOWNLOADED = "Log file downloaded successfully.";
    public static final String LOG_FILE_CLEARED = "Log file cleared successfully.";

    //GENERIC / SYSTEM LOGS
    public static final String SYSTEM_STARTUP = "Application started successfully.";
    public static final String SYSTEM_SHUTDOWN = "Application shutting down.";
    public static final String UNEXPECTED_ERROR = "Unexpected error occurred: {}";
}
