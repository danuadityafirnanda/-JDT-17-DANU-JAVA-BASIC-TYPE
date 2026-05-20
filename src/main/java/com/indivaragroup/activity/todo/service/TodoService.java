package com.indivaragroup.activity.todo.service;

import com.indivaragroup.activity.todo.dto.TaskDTO;
import com.indivaragroup.activity.todo.model.TaskStatus;
import com.indivaragroup.activity.todo.model.UserRole;
import com.indivaragroup.activity.todo.model.Task;
import com.indivaragroup.activity.todo.model.User;
import com.indivaragroup.activity.todo.model.Subtask;

import java.util.ArrayList;

public class TodoService {

    public void calculateTaskProgress(Task task) {
        if (task.status.equals(TaskStatus.done)) {
            task.progressPercentage = 100.0;
            return;
        }

        if (task.subtasks.size() > 0) {
            int doneCount = 0;
            for (int i = 0; i < task.subtasks.size(); i++) {
                if (task.subtasks.get(i).isDone) {
                    doneCount++;
                }
            }
            task.progressPercentage = ((double) doneCount / task.subtasks.size()) * 100.0;
            return;
        }

        if (task.status.equals(TaskStatus.open)) task.progressPercentage = 0.0;
        else if (task.status.equals(TaskStatus.inProgress)) task.progressPercentage = 50.0;
        else if (task.status.equals(TaskStatus.readyReview)) task.progressPercentage = 80.0;
        else task.progressPercentage = 0.0;
    }

    public double getProjectProgress(ArrayList<Task> allTasks) {
        double bobotTotal = 0.0;
        double bobotSelesai = 0.0;

        for (int i = 0; i < allTasks.size(); i++) {
            Task task = allTasks.get(i);
            calculateTaskProgress(task);

            if (!task.status.equals(TaskStatus.cancelled)) {
                bobotTotal += task.weight;
                bobotSelesai += (task.weight * (task.progressPercentage / 100.0));
            }
        }

        if (bobotTotal == 0) return 0.0;
        return (bobotSelesai / bobotTotal) * 100.0;
    }

    public double getWorkload(ArrayList<Task> allTasks, String assigneeName) {
        double workload = 0.0;
        for (int i = 0; i < allTasks.size(); i++) {
            Task task = allTasks.get(i);

            boolean isAktif = task.status.equals(TaskStatus.open) ||
                    task.status.equals(TaskStatus.inProgress) ||
                    task.status.equals(TaskStatus.readyReview);

            if (isAktif && task.assignee.name.equalsIgnoreCase(assigneeName)) {
                workload += task.estimatedHour;
            }
        }
        return workload;
    }

    public boolean isWorkloadSafe(ArrayList<Task> allTasks, String assigneeName, double additionalHours) {
        double maxWorkloadHours = 40.0;
        return (getWorkload(allTasks, assigneeName) + additionalHours) <= maxWorkloadHours;
    }

    public boolean approveToDone(Task task, User actor) {
        if (task.reviewer.name.equalsIgnoreCase(actor.name) && actor.role.equals(UserRole.reviewer)) {
            task.status = TaskStatus.done;
            calculateTaskProgress(task);
            return true;
        }
        return false;
    }

    // Requirement 4.5
    public double getVariance(Task task) {
        return task.actualHour - task.estimatedHour;
    }

    public double getProductivity(Task task) {
        if (task.actualHour == 0) return 0.0;
        return (task.estimatedHour / task.actualHour) * 100.0;
    }

    public boolean isOverdue(Task task, String currentDate) {
        boolean belumSelesai = !task.status.equals(TaskStatus.done);
        boolean lewatWaktu = currentDate.compareTo(task.dueDate) > 0;
        return belumSelesai && lewatWaktu;
    }

    public TaskDTO generateReport(Task task, String currentDate) {
        calculateTaskProgress(task);

        ArrayList<String> stDetails = new ArrayList<>();
        for (int i = 0; i < task.subtasks.size(); i++) {
            Subtask st = task.subtasks.get(i);
            String labelStatus = st.isDone ? "[SELESAI]" : "[BELUM]";
            stDetails.add(st.title + " " + labelStatus);
        }

        return new TaskDTO(
                task.taskId, task.project, task.title, task.description, task.assignee.name,
                task.priority, task.status, task.startDate, task.dueDate, task.estimatedHour,
                task.actualHour, task.weight, task.progressPercentage, task.reviewer.name,
                task.createdBy.name, getVariance(task), getProductivity(task), isOverdue(task, currentDate),
                stDetails
        );
    }
}