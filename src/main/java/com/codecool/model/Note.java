package com.codecool.model;

import java.time.LocalDate;

public record Note(String header, String content, String author, LocalDate creationDate) {
}
