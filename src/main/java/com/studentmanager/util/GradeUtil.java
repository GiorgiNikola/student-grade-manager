package com.studentmanager.util;

import java.util.List;

public class GradeUtil {
    private GradeUtil() {}

    public static double calculateAverage(List<Integer> grades) {
        return grades.stream()
                .mapToDouble(Integer::doubleValue)
                .average()
                .orElse(0.0);
    }

    public static boolean isPassing(double average) {
        return  average >= 60;
    }

    public static String getLetterGrade(double average) {
        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return  "F";
        }
    }

    public static int findHighest(List<Integer> grades) {
        return grades.stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElseThrow(() -> new IllegalStateException("There are no grades!"));
    }

    public static int findLowest(List<Integer> grades) {
        return grades.stream()
                .mapToInt(Integer::intValue)
                .min()
                .orElseThrow(() -> new IllegalStateException("There are no grades!"));
    }
}
