package com.allan.moodtracker.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Mood {

    private final String name;
    private String notes;
    private final LocalDate date;
    private final LocalTime time;

    public Mood(String name, String notes, LocalDate date, LocalTime time) {
        this.name = name;
        this.notes = notes;
        this.date = date;
        this.time = time;
    }

    public String getName() {
        return name;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    @Override
    public String toString() {
        return "Humor: " + getName() + " | " +
               "Data: " + getDate() + " | " +
               "Hora: " + getTime() + " | " +
               "Notas: " + getNotes();
    }
}
