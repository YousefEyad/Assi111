package com.example.myapplication;

public class MissionModel {
    private String title;
    private String date;
    private String difficulty;
    private String types;
    private boolean requiresGuide;
    private boolean completed;

    public MissionModel(String title, String date, String difficulty, String types, boolean requiresGuide, boolean completed) {
        this.title = title;
        this.date = date;
        this.difficulty = difficulty;
        this.types = types;
        this.requiresGuide = requiresGuide;
        this.completed = completed;
    }

    public String getTitle() { return title; }
    public String getDate() { return date; }
    public String getDifficulty() { return difficulty; }
    public String getTypes() { return types; }
    public boolean isRequiresGuide() { return requiresGuide; }
    public boolean isCompleted() { return completed; }

    public void setCompleted(boolean completed) { this.completed = completed; }
}
