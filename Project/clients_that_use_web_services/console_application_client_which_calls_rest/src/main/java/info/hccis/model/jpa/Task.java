package info.hccis.model.jpa;

import info.hccis.student.util.CisUtility;

public class Task {

    private Integer id;
    private String taskName;
    private String description;
    private String dueDate;
    private Integer estimatedTime;
    private String status;
    private String notes;
    private String category;
    private String priority;
    private Integer priorityScore;

    public Task() {
        this.taskName = "";
        this.description = "";
        this.dueDate = CisUtility.getCurrentDate("yyyy-MM-dd");
        this.estimatedTime = 0;
        this.status = "";
        this.notes = "";
        this.category = "";
        this.priority = "";
        this.priorityScore = 0;
    }

    public void getInformation() {

        taskName = CisUtility.getInputString("Enter task name: ");

        description = CisUtility.getInputString("Enter description: ");

        dueDate = CisUtility.getInputString(
                "Enter due date (yyyy-MM-dd): ");

        estimatedTime = CisUtility.getInputInt(
                "Enter estimated time in minutes: ");

        status = CisUtility.getInputString(
                "Enter status (done/undone): ");

        notes = CisUtility.getInputString("Enter notes: ");

        category = CisUtility.getInputString(
                "Enter category (School/Work/Personal): ");

        priority = CisUtility.getInputString(
                "Enter priority (High/Medium/Low): ");
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Integer getPriorityScore() {
        return priorityScore;
    }

    public void setPriorityScore(Integer priorityScore) {
        this.priorityScore = priorityScore;
    }

    public void display() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "\n========== TASK DETAILS ==========\n" +
                "Task ID:        " + id + "\n" +
                "Task Name:      " + taskName + "\n" +
                "Description:    " + description + "\n" +
                "Due Date:       " + dueDate + "\n" +
                "Estimated Time: " + estimatedTime + " minutes\n" +
                "Status:         " + status + "\n" +
                "Notes:          " + notes + "\n" +
                "Category:       " + category + "\n" +
                "Priority:       " + priority + "\n" +
                "Priority Score: " + priorityScore + "\n" +
                "==================================";
    }
}