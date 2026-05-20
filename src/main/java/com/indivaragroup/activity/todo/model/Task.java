package com.indivaragroup.activity.todo.model;

import java.util.ArrayList;

public class Task {
    public String taskId;
    public String project;
    public String title;
    public String description;
    public String startDate;
    public String dueDate;

    public User assignee;
    public User reviewer;
    public User createdBy;

    public String priority;
    public String status;
    public double estimatedHour;
    public double actualHour;
    public double weight;
    public double progressPercentage;

    public ArrayList<Subtask> subtasks;

    public Task(String taskId, String project, String title, String description, String startDate, String dueDate,
                User assignee, User reviewer, User createdBy, String priority, double estimatedHour, double weight) {

        this.taskId = taskId;
        this.project = project;
        this.title = title;
        this.description = description;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.assignee = assignee;
        this.reviewer = reviewer;
        this.createdBy = createdBy;
        this.priority = priority;
        this.estimatedHour = estimatedHour;
        this.weight = weight;

        this.status = TaskStatus.open;
        this.actualHour = 0.0;
        this.progressPercentage = 0.0;
        this.subtasks = new ArrayList<>();
    }
}