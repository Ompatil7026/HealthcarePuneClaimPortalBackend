package com.example.healthcareclaimportal.constant;

public class ExceptionConstant {

    private ExceptionConstant() {
        throw new IllegalStateException("Utility class");
    }

    // Generic error messages
    public static final String INTERNAL_SERVER_ERROR = "An unexpected error occurred. Please try again later.";
    public static final String BAD_REQUEST = "Invalid request parameters.";
    public static final String UNAUTHORIZED = "You are not authorized to perform this action.";
    public static final String FORBIDDEN = "Access denied.";
    public static final String RESOURCE_NOT_FOUND = "Requested resource not found.";
    public static final String INVALID_CREDENTIALS = "Invalid username or password.";
    public static final String TOKEN_BLACKLISTED = "Token is blacklisted. Please login again.";

    //USER / AUTHENTICATION ERRORS
    public static final String PASSWORD_MISMATCH = "Password and confirm password must match";
    public static final String ROLE_NOT_FOUND = "Role not found: ";
    public static final String USER_NOT_FOUND = "User not found with identifier: ";
    public static final String ACCOUNT_LOCKED = "User account is locked. Please contact admin.";
    public static final String TOKEN_EXPIRED = "JWT token has expired";
    public static final String TOKEN_INVALID = "Invalid JWT token";

    //VALIDATION ERRORS
    public static final String EMAIL_ALREADY_EXISTS = "Email is already registered: ";
    public static final String MOBILE_ALREADY_EXISTS = "Mobile number is already registered: ";
    public static final String INVALID_EMAIL_FORMAT = "Invalid email format";
    public static final String INVALID_MOBILE_NUMBER = "Invalid mobile number";
    public static final String INVALID_PASSWORD_FORMAT = "Password must contain at least one uppercase letter, one lowercase letter, one digit, one special character, and be at least 8 characters long";
    public static final String REQUIRED_FIELD_MISSING = "Required field is missing: ";

    //DATABASE / DATA ERRORS
    public static final String DATA_NOT_FOUND = "Requested data not found";
    public static final String DUPLICATE_ENTRY = "Duplicate entry found in database";
    public static final String DATABASE_ERROR = "Database operation failed: ";

    public static final String ATTACHMENT_NOT_FOUND ="Attachment not found with id: ";
    public static final String FILE_EMPTY = "File is empty";
    public static final String FILE_SIZE_EXCEEDED = "File exceeds max size of 5 MB";
    public static final String FILE_TYPE_NOT_ALLOWED = "File type not allowed. Allowed types: pdf, jpg, jpeg, png";


}
