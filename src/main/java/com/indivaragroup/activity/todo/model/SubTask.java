package com.indivaragroup.activity.todo.model;

public class Subtask {
    public String title;
    public boolean isDone;

    public Subtask(String title) {
        this.title = title;
        this.isDone = false;
    }
}
