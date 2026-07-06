package com.system.util;

public class Validator {
    private Validator() {}

    public static boolean validateName(String name) {
        if (name == null) return false;
        String trimmed = name.trim();
        if (trimmed.length() < 2 || trimmed.length() > 100) return false;
        return trimmed.matches("^[\\p{L} ]+$");
    }

    public static boolean validateAgencyNumber(String agency) {
        if (agency == null) return false;
        return agency.matches("^\\d{4}-\\d$");
    }

    public static boolean validateClientNumber(String client) {
        if (client == null) return false;
        return client.matches("^\\d{4}-\\d$");
    }

    public static boolean validatePassword(String password) {
        if (password == null) return false;
        return password.matches("^\\d{6}$");
    }
}
