package com.indivaragroup.activity.todo.dto;

import java.util.ArrayList;

public class TaskDTO {
    public String taskId;
    public String project;
    public String title;
    public String description;
    public String assigneeName;
    public String priority;
    public String status;
    public String startDate;
    public String dueDate;
    public double estimatedHour;
    public double actualHour;
    public double weight;
    public double progress;
    public String reviewerName;
    public String createdByName;

    public double variance;
    public double productivity;
    public boolean isOverdue;

    public ArrayList<String> subtaskDetails;

    public TaskDTO(String taskId, String project, String title, String description, String assigneeName,
                   String priority, String status, String startDate, String dueDate, double estimatedHour,
                   double actualHour, double weight, double progress, String reviewerName, String createdByName,
                   double variance, double productivity, boolean isOverdue, ArrayList<String> subtaskDetails) {

        this.taskId = taskId;
        this.project = project;
        this.title = title;
        this.description = description;
        this.assigneeName = assigneeName;
        this.priority = priority;
        this.status = status;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.estimatedHour = estimatedHour;
        this.actualHour = actualHour;
        this.weight = weight;
        this.progress = progress;
        this.reviewerName = reviewerName;
        this.createdByName = createdByName;

        this.variance = variance;
        this.productivity = productivity;
        this.isOverdue = isOverdue;
        this.subtaskDetails = subtaskDetails;
    }
}