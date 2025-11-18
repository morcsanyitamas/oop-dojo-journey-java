package com.codecool.model;

import java.time.LocalDate;
import java.util.List;

public class Student extends User {
    private LocalDate currentModuleStartDate;
    private List<Note> notes;
    private List<AttendanceRecord> attendance;

    public Student(Location location, String name, LocalDate startedDate, String email,
                   LocalDate currentModuleStartDate, List<Note> notes, List<AttendanceRecord> attendance) {
        super(location, name, startedDate, email);
        this.currentModuleStartDate = currentModuleStartDate;
        this.notes = notes;
        this.attendance = attendance;
    }

    public List<AttendanceRecord> getAttendance(){
        return List.copyOf(attendance);
    }
}