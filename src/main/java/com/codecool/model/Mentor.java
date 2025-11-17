package com.codecool.model;

public class Mentor extends User{
    private LearningModule currentModule;
    private String githubAccount;

    public Mentor(Location location, String name, java.time.LocalDate startedDate, String email,
                  LearningModule currentModule, String githubAccount) {
        super(location, name, startedDate, email);
        this.currentModule = currentModule;
        this.githubAccount = githubAccount;
    }
}