package com.indivaragroup.report.activity.todo.model;

public class SubTask {
    private String title;
    private boolean isDone;

    public SubTask(String title) {
        this.title = title;
        this.isDone = false;
    }

    public String getTitle() { return title; }
    public boolean isDone() { return isDone; }
    public void setDone(boolean done) { this.isDone = done; }
}
