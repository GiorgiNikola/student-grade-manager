package com.studentmanager;

import com.studentmanager.exception.InvalidGradeException;
import com.studentmanager.exception.StudentNotFoundException;
import com.studentmanager.model.Student;
import com.studentmanager.service.StudentService;

import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        StudentService studentService = new StudentService();
        studentService.addStudent(new Student("1", "Giorgi", 21));
        studentService.addStudent(new Student("2", "Luka", 22));
        studentService.addStudent(new Student("3", "Nikolozi", 18));
        studentService.addStudent(new Student("4", "Erekle", 23));
        studentService.addStudent(new Student("5", "Ushangi", 19));
        studentService.addStudent(new Student("6", "Sandro", 20));
        studentService.addStudent(new Student("7", "John", 22));
        studentService.addStudent(new Student("8", "Naomi", 19));

        // Giorgi - high performer
        studentService.addGrade("1", 92);
        studentService.addGrade("1", 88);
        studentService.addGrade("1", 95);

        // Luka - good
        studentService.addGrade("2", 78);
        studentService.addGrade("2", 82);
        studentService.addGrade("2", 75);

        // Nikolozi - average
        studentService.addGrade("3", 65);
        studentService.addGrade("3", 70);
        studentService.addGrade("3", 68);

        // Erekle - borderline passing
        studentService.addGrade("4", 61);
        studentService.addGrade("4", 58);
        studentService.addGrade("4", 63);

        // Ushangi - failing
        studentService.addGrade("5", 45);
        studentService.addGrade("5", 50);
        studentService.addGrade("5", 40);

        // Sandro - failing
        studentService.addGrade("6", 35);
        studentService.addGrade("6", 42);
        studentService.addGrade("6", 38);

        // John - very good
        studentService.addGrade("7", 85);
        studentService.addGrade("7", 90);
        studentService.addGrade("7", 88);

        // Naomi - average
        studentService.addGrade("8", 72);
        studentService.addGrade("8", 68);
        studentService.addGrade("8", 74);

        try {
            studentService.addGrade("8", 102);
        } catch (InvalidGradeException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            studentService.addGrade("9", 89);
        } catch (StudentNotFoundException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        studentService.getTopStudent()
                        .ifPresent(s ->
                                System.out.println("Top student: " + s.getName())
                        );

        System.out.println("Passing students: " + studentService.getPassingStudents().stream().map(Student::getName).toList());
        System.out.println("Failing students: " + studentService.getFailingStudents().stream().map(Student::getName).toList());
        System.out.println("Students sorted by average: " + studentService.getStudentsSortedByAverage().stream().map(Student::getName).toList());
        System.out.println("Grade distribution: " + studentService.getGradeDistribution());
        studentService.printReport();
    }
}
