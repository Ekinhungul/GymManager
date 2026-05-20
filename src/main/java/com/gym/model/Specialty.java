package com.gym.model;

public enum Specialty {
    FITNESS("Fitness"),
    PILATES("Pilates"),
    CROSSFIT("CrossFit");

    private final String displayName;

    Specialty(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static boolean isValid(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        for (Specialty s : values()) {
            if (s.displayName.equalsIgnoreCase(input.trim())) {
                return true;
            }
        }
        return false;
    }
}
