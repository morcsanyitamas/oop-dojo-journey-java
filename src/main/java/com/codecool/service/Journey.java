package com.codecool.service;

import com.codecool.model.LearningModule;
import com.codecool.model.Mentor;
import com.codecool.model.Student;
import com.codecool.model.User;

import java.util.List;

public class Journey {
    List<Mentor> mentors;
    List<LearningModule> modules;

    public Journey(List<Mentor> mentors, List<LearningModule> modules) {
        this.mentors = mentors;
        this.modules = modules;
    }

    List<User> getUsersByStartDate() {
        // implementation here
        return null;
    }
    String getStudentNamesByModule(LearningModule module) {
        // implementation here
        return null;
    }

    List<Student> getStudentAlwaysPresent() {
        // implementation here
        return null;
    }
}
