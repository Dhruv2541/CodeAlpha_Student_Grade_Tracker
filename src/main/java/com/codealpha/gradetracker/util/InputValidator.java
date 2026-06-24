package com.codealpha.gradetracker.util;

public class InputValidator {

    public static boolean isValidGrade(double grade) 
    {
        return grade >= 0.0 && grade <= 100.0;
    }

    public static boolean isValidName(String name) 
    {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean isValidMenuChoice(int choice, int max) {
        return choice >= 1 && choice <= max;
    }
}
