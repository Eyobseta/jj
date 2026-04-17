package com.tracker.model;

import java.time.LocalDate;

public class Activity {
    private String name;
    private int duration; // in minutes
    private LocalDate date;

    public Activity(String name, int duration, LocalDate date) {
        this.name = name;
        this.duration = duration;
        this.date = date;
    }

    // Getters and Setters
    public String getName() { return name; }
    public int getDuration() { return duration; }
    public LocalDate getDate() { return date; }

    @Override
    public String toString() {
        // Formatted for file storage: Name,Duration,Date
        return name + "," + duration + "," + date;
    }
}