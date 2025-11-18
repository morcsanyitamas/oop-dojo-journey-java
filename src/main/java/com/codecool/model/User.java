package com.codecool.model;

import java.time.LocalDate;

public abstract class User {
    private Location location;
    private String name;
    private LocalDate startedDate;
    private String email;

    public User(Location location, String name, LocalDate startedDate, String email) {
        this.location = location;
        this.name = name;
        this.startedDate = startedDate;
        this.email = email;
    }

    public String getName(){
        return name;
    }

    public LocalDate getStartedDate(){
        return startedDate;
    }
}
