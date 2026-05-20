package com.indivaragroup.report.activity.todo.model.enums;

public enum TaskStatus {
    OPEN(0.0),
    IN_PROGRESS(50.0),
    READY_REVIEW(80.0),
    DONE(100.0),
    CANCELLED(0.0);

    private double progressPercentage;

    TaskStatus(double progressPercentage) {
        this.progressPercentage = progressPercentage;
    }

    public double getProgressPercentage() {
        return progressPercentage;
    }
}
