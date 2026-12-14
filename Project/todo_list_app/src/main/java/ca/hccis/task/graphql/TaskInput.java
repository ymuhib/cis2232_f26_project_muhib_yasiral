package ca.hccis.task.graphql;

import ca.hccis.task.jpa.entity.Task;

/**
 * Class to hold task input data for GraphQL mutations.
 *
 * @author Yasir Al Muhib
 */

public class TaskInput {

    public String taskName;
    public String description;
    public String dueDate;
    public Integer estimatedTime;
    public String status;
    public String notes;
    public String category;
    public String priority;

    public Task toEntity() {
        Task e = new Task();

        e.setTaskName(this.taskName);
        e.setDescription(this.description);
        e.setDueDate(this.dueDate);
        e.setEstimatedTime(this.estimatedTime);
        e.setStatus(this.status);
        e.setNotes(this.notes);
        e.setCategory(this.category);
        e.setPriority(this.priority);

        // priorityScore will be computed in BO before save
        return e;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public Integer getEstimatedTime() {
        return estimatedTime;
    }

    public void setEstimatedTime(Integer estimatedTime) {
        this.estimatedTime = estimatedTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
