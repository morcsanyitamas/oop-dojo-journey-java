package com.codecool.model;

import java.time.LocalDate;

public record AttendanceRecord (LocalDate date, AttendanceStatus status){
    public boolean isPresent() {
        return this.status == AttendanceStatus.PRESENT;
    }
}
