package com.studentmanager.model;

import com.studentmanager.exception.InvalidGradeException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student {
    private String id;
    private String name;
    private int age;
    private List<Integer> grades;

    public Student (String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
        grades = new ArrayList<>();
    }

    public boolean addGrade(int grade) {
        if (grade < 0) {
            throw new InvalidGradeException("Grade can not be lower than 0!");
        } else if (grade > 100) {
            throw new InvalidGradeException("Grade can not be higher than 100!");
        }
        return grades.add(grade);
    }

    public List<Integer> getGrades() {
        return Collections.unmodifiableList(grades);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student[" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", grades=" + grades +
                ']';
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Student student)) return false;

        return id.equals(student.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
