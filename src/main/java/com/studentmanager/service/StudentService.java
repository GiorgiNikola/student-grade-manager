package com.studentmanager.service;

import com.studentmanager.exception.StudentNotFoundException;
import com.studentmanager.model.Student;
import com.studentmanager.util.GradeUtil;

import java.util.*;
import java.util.stream.Collectors;

public class StudentService {
    private Map<String, Student> students;

    public StudentService() {
        students = new HashMap<>();
    }

    public Student addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (students.containsKey(student.getId())) {
            throw new IllegalArgumentException("Student with id " + student.getId() + " already exists!");
        }
        return students.put(student.getId(), student);
    }

    public void removeStudent(String id) {
        if (!students.containsKey(id)) {
            throw new StudentNotFoundException("Student with id " + id + " not found");
        }
        students.remove(id);
    }

    public Student getStudent(String id) {
        Student student = students.get(id);
        if (student == null) {
            throw new StudentNotFoundException("Student with id " + id + " not found");
        }
        return student;
    }

    public List<Student> getAllStudents() {
        return Collections.unmodifiableList(students.values().stream().toList());
    }

    public void addGrade(String studentId, int grade) {
        getStudent(studentId).addGrade(grade);
    }

    public double getStudentAverage(String studentId) {
        Student student = getStudent(studentId);
        return GradeUtil.calculateAverage(student.getGrades());
    }

    public Optional<Student> getTopStudent() {
        return getAllStudents().stream()
                .max(Comparator.comparingDouble(s -> getStudentAverage(s.getId())));
    }

    public List<Student> getPassingStudents() {
        return getAllStudents().stream()
                .filter(s ->GradeUtil.isPassing(getStudentAverage(s.getId())))
                .toList();
    }

    public List<Student> getFailingStudents() {
        return getAllStudents().stream()
                .filter(s -> !GradeUtil.isPassing(getStudentAverage(s.getId())))
                .toList();
    }

    public Map<Boolean, List<Student>> groupByPassFail() {
        return getAllStudents().stream()
                .collect(Collectors.partitioningBy(
                        s -> GradeUtil.isPassing(getStudentAverage(s.getId()))
                ));
    }

    public List<Student> getStudentsSortedByAverage() {
        return getAllStudents().stream()
                .sorted(Comparator.comparingDouble(
                        (Student s) -> getStudentAverage(s.getId())
                ).reversed()).toList();
    }

    public double getAverageOfAllGrades() {
        return getAllStudents().stream()
                .mapToDouble(s -> getStudentAverage(s.getId()))
                .average()
                .orElse(0.0);
    }

    public Map<String, Long> getGradeDistribution() {
        return getAllStudents().stream()
                .map(s -> getStudentAverage(s.getId()))
                .collect(Collectors.groupingBy(
                        GradeUtil::getLetterGrade,
                        Collectors.counting()
                ));
    }

    public void printReport() {
        System.out.println("========== STUDENT REPORT ==========");
        System.out.println("Total students: " + getAllStudents().size());
        System.out.println("Total passing student: " + getPassingStudents().size() + ", total failing students: " + getFailingStudents().size());
        getTopStudent().ifPresent(s ->
                System.out.println("Top student: " + s.getName()
                        + " — average: " + getStudentAverage(s.getId()))
        );
        System.out.println("\nGrade distribution: ");
        getGradeDistribution()
                .forEach((grade, count) ->
                        System.out.println("  " + grade + ": " + count + " students"));
        System.out.println("\nAll students sorted by average:");
        getStudentsSortedByAverage()
                .forEach(s -> {
                    double avg = getStudentAverage(s.getId());
                    System.out.println("  " + s.getName()
                            + " — average: " + avg
                            + " — grade: " + GradeUtil.getLetterGrade(avg));
                });
        System.out.println("====================================");
    }
}
