package com.example.jameai;

    /** Checks the register and login fields. Each method returns the error text, or null if valid. */
public class AuthValidator {

// Firebase Auth needs an email, but students log in with their university ID.
// example.com is a reserved domain, so nobody can own these addresses.
private static final String EMAIL_DOMAIN = "@jame3i.example.com";

public static String fullNameError(String name) {
if (isBlank(name)) {
 return "Full name is required";
}
            return null;
}
        /** Login only checks that the password is not empty. Firebase checks if it is correct. */
        public static String loginPasswordError(String password) {
            if (password == null || password.isEmpty()) {
                return "Password is required";
            }
            return null;
        }

public static String universityIdError(String id) {
    if (isBlank(id)) {return "University ID is required";}
    if (!id.trim().matches("[0-9]{6,12}")) {
        return "University ID must be 6 to 12 digits";}
    return null;
        }
        public static String passwordError(String password) {
            if (password == null || password.length() < 8) {
                return "Password must be at least 8 characters";
            }
            if (!password.matches(".*[0-9].*")) {
                return "Password must contain a number";
            }
            if (!password.matches(".*[A-Z].*")) {
                return "Password must contain an uppercase letter";
            }
            return null;
        }

        public static String universityError(String university) {
            if (isBlank(university)) {
                return "Please select your university";
            }
            return null;
        }

        public static String toEmail(String universityId) {
            return universityId.trim() + EMAIL_DOMAIN;
        }

        private static boolean isBlank(String text) {
            return text == null || text.trim().isEmpty();
        }
    }

