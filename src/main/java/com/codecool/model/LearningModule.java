package com.codecool.model;

import java.util.ArrayList;
import java.util.List;

public class LearningModule {
    private String name;
    private Color color;
    private List<Student> students;

    public LearningModule(String name, Color color) {
        this.name = name;
        this.color = color;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        this.students.add(student);
    }

    public List<Student> getStudents(){
        return List.copyOf(students);
    }

    public String getName(){
        return name;
    }
}
