package com.mycompany.assignment1b;

// Main Task class - this is the parent class
abstract class Task {
    protected String name;
    protected String number;
    protected boolean isDone;
    
    // This sets up a new task
    public Task(String name, String number) {
        this.name = name;
        this.number = number;
        this.isDone = false; // new tasks are not done yet
    }
    
    // These methods must be written by the child classes
    public abstract String getType();
    public abstract String getInfo();
    
    // This method marks a task as finished
    public void markAsDone() {
        this.isDone = true;
    }
    
    // Simple getter methods
    public String getTaskName() {
        return name;
    }
    
    public String getTaskNumber() {
        return number;
    }
    
    public boolean isCompleted() {
        return isDone;
    }
    
    // Shows if task is done or not
    public String getStatus() {
        if (isDone) {
            return "DONE";
        } else {
            return "PENDING";
        }
    }
    
    // Shows the complete task information
    public String displayTask() {
        return "Task number: " + number + ": " + name + 
               ", " + getInfo() + ", Status: " + getStatus();
    }
}

// Personal Task class - for personal stuff
class PersonalTask extends Task {
    private String importance;
    
    // Creates a new personal task
    public PersonalTask(String name, String number, String importance) {
        super(name, number); // calls the parent constructor
        this.importance = importance;
    }
    
    // Required methods from parent class
    public String getType() {
        return "Personal";
    }
    
    public String getInfo() {
        return "Personal - Priority: " + importance;
    }
    
    // Get the importance level
    public String getPriority() {
        return importance;
    }
    
    // Change the importance level
    public void setPriority(String importance) {
        this.importance = importance;
    }
}

// Work Task class - for work stuff
class WorkTask extends Task {
    private String dueDate;
    private String projectName;
    
    // Creates a new work task
    public WorkTask(String name, String number, String dueDate, String projectName) {
        super(name, number); // calls the parent constructor
        this.dueDate = dueDate;
        this.projectName = projectName;
    }
    
    // Required methods from parent class
    public String getType() {
        return "Work";
    }
    
    public String getInfo() {
        return "Work - Project: " + projectName + ", Due: " + dueDate;
    }
    
    // Get methods
    public String getDeadline() {
        return dueDate;
    }
    
    public String getProject() {
        return projectName;
    }
    
    // Set methods to change values
    public void setDeadline(String dueDate) {
        this.dueDate = dueDate;
    }
    
    public void setProject(String projectName) {
        this.projectName = projectName;
    }
}