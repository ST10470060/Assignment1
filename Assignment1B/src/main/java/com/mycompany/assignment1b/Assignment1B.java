/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.assignment1b;
import java.util.Scanner;
/**
 *
 * @author jeanl
 */
public class Assignment1B {
    public static void main(String[] args) {
        Structure todoList = new Structure();
        Scanner input = new Scanner(System.in);
        String startChoice;
        int menuChoice;
        
        // Ask if they want to start the program
        System.out.println("Do you want to use the TO-DO List?");
        System.out.println("Type 1 to start or anything else to quit");
        startChoice = input.nextLine();
        
        if (startChoice.equals("1")) {
            // Show the menu and keep running until they quit
            do {
                System.out.println("=====================================");
                System.out.println("");
                System.out.println("     MY TO-DO LIST");
                System.out.println("What would you like to do?");
                System.out.println("1 - Add a new task");
                System.out.println("2 - Look at all my tasks");
                System.out.println("3 - Delete a task");
                System.out.println("4 - Mark a task as finished");
                System.out.println("5 - Quit the program");
                System.out.println("");
                System.out.println("=====================================");
                System.out.println("");
                
                System.out.print("What do you choose? ");
                menuChoice = input.nextInt();
                input.nextLine(); // clear the scanner
                
                if (menuChoice == 1) {
                    // Add a new task
                    todoList.AddTask();
                } else if (menuChoice == 2) {
                    // Look at all tasks
                    todoList.ViewTasks();
                } else if (menuChoice == 3) {
                    // Delete a task
                    todoList.RemoveTask();
                } else if (menuChoice == 4) {
                    // Mark task as done
                    todoList.MarkTask();
                } else if (menuChoice == 5) {
                    // Quit the program
                    System.out.println("Thanks for using my TO-DO List!");
                    input.close();
                    break; // exit the loop
                } else {
                    System.out.println("That's not a valid choice! Please try again.");
                }
                
                // Wait before showing menu again
                if (menuChoice != 5) {
                    System.out.println("");
                    System.out.println("Press Enter when you're ready to continue...");
                    input.nextLine();
                }
                
            } while (menuChoice != 5);
        } else {
            // They don't want to start
            System.out.println("Maybe next time! Bye!");
            input.close();
        }
    }
}
/*REFERENCES
    Anthropic. (2024). Claude (version 2.1) [Large language model]. Personal communication. 2 September 2025. https://claude.ai
    Farrell, J. (2023). Java programming. Boston, MA: Cengage.
*/