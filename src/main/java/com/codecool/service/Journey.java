package com.codecool.service;

import com.codecool.model.LearningModule;
import com.codecool.model.Mentor;
import com.codecool.model.Student;
import com.codecool.model.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Journey {
    List<Mentor> mentors;
    List<LearningModule> modules;

    public Journey(List<Mentor> mentors, List<LearningModule> modules) {
        this.mentors = mentors;
        this.modules = modules;
    }

    List<User> getUsersByStartDate(LocalDate startDate) {
        return Stream.concat(
                        mentors.stream(),
                        modules.stream().flatMap(module -> module.getStudents().stream())
                ).filter(user -> user.getStartedDate().equals(startDate))
                .toList();
    }

    List<String> getStudentNamesByModule(String moduleName) {
        List<String> studentNames = new ArrayList<>();
        for (LearningModule module : modules) {
            if (module.getName().equals(moduleName)) {
                for (Student student : module.getStudents()) {
                    studentNames.add(student.getName());
                }
                return studentNames;
            }
        }
        return studentNames;
    }

    List<Student> getStudentAlwaysPresent() {
        List<Student> alwaysPresentStudents = new ArrayList<>();
        for (LearningModule module : modules) {
            for (Student student : module.getStudents()) {
                boolean alwaysPresent = true;
                for (var record : student.getAttendance()) {
                    if (!record.isPresent()) {
                        alwaysPresent = false;
                        break;
                    }
                }
                if (alwaysPresent) {
                    alwaysPresentStudents.add(student);
                }
            }
        }
        return alwaysPresentStudents;
    }
}
