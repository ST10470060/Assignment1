package com.mycompany.assignment1b;

import java.util.ArrayList;
import java.util.Scanner;

public class Structure {
    Scanner input = new Scanner(System.in);
    private ArrayList<Task> taskList = new ArrayList<>();
    private int counter = 1;
    
    // Simple getter method
    public ArrayList<Task> getTaskList() {
        return taskList;
    }
    
    // Simple setter method
    public void setTaskList(ArrayList<Task> taskList) {
        this.taskList = taskList;
    }
    
    public void AddTask() {
        System.out.println("What kind of task do you want to add?");
        System.out.println("Type 1 for Personal Task");
        System.out.println("Type 2 for Work Task");
        System.out.print("Your choice: ");
        
        int choice = input.nextInt();
        input.nextLine(); // clear the line
        
        System.out.print("What is the task? ");
        String name = input.nextLine();
        String number = String.valueOf(counter);
        counter = counter + 1; // increase counter
        switch (choice) {
            case 1:
                {
                    // Personal task
                    System.out.print("How important is it? (High, Medium, or Low): ");
                    String importance = input.nextLine();
                    PersonalTask newTask = new PersonalTask(name, number, importance);
                    taskList.add(newTask);
                    System.out.println("Your personal task has been added!");
                    break;
                }
            case 2:
                {
                    // Work task
                    System.out.print("When is it due? ");
                    String dueDate = input.nextLine();
                    System.out.print("Which project is this for? ");
                    String projectName = input.nextLine();
                    WorkTask newTask = new WorkTask(name, number, dueDate, projectName);
                    taskList.add(newTask);
                    System.out.println("Your work task has been added!");
                    break;
                }
            default:
                System.out.println("That's not a valid choice!");
                counter = counter - 1; // go back one number
                break;
        }
    }
    
    public void ViewTasks() {
        System.out.println("Here are all your tasks:");
        System.out.println("------------------------");
        
        if (taskList.size() == 0) {
            System.out.println("You don't have any tasks yet.");
        } else {
            for (int i = 0; i < taskList.size(); i++) {
                Task currentTask = taskList.get(i);
                System.out.println(currentTask.displayTask());
            }
            System.out.println("You have " + taskList.size() + " tasks total.");
        }
    }
    
    public void RemoveTask() {
        System.out.println("Which task do you want to delete?");
        System.out.println("----------------------------------");
        
        if (taskList.size() == 0) {
            System.out.println("You don't have any tasks to remove.");
        } else {
            // Show the tasks first
            ViewTasks();
            
            System.out.print("Enter the task number you want to delete: ");
            String numberToDelete = input.nextLine();
            
            // Look for the task
            Task taskToDelete = null;
            for (int i = 0; i < taskList.size(); i++) {
                Task currentTask = taskList.get(i);
                if (currentTask.getTaskNumber().equals(numberToDelete)) {
                    taskToDelete = currentTask;
                    break;
                }
            }
            
            if (taskToDelete != null) {
                taskList.remove(taskToDelete);
                System.out.println("I deleted the task: " + taskToDelete.getTaskName());
            } else {
                System.out.println("I couldn't find that task number!");
            }
        }
    }
    
    public void MarkTask() {
        System.out.println("Which task did you finish?");
        System.out.println("--------------------------");
        
        if (taskList.size() == 0) {
            System.out.println("You don't have any tasks to mark as done.");
        } else {
            // Show all tasks first
            ViewTasks();
            
            System.out.print("Enter the number of the task you completed: ");
            String completedNumber = input.nextLine();
            
            // Find the task
            boolean found = false;
            for (int i = 0; i < taskList.size(); i++) {
                Task currentTask = taskList.get(i);
                if (currentTask.getTaskNumber().equals(completedNumber)) {
                    if (currentTask.isCompleted()) {
                        System.out.println("You already marked this task as done!");
                    } else {
                        currentTask.markAsDone();
                        System.out.println("Great job! You finished: " + currentTask.getTaskName());
                    }
                    found = true;
                    break;
                }
            }
            
            if (!found) {
                System.out.println("I couldn't find that task number!");
            }
        }
    }
}