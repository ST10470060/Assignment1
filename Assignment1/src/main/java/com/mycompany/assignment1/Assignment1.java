/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.assignment1;

import java.util.Scanner;

/**
 *
 * @author jeanl
 */
public class Assignment1 {

    public static void main(String[] args) {
        SeriesModel input = new SeriesModel();
        Scanner scanner = new Scanner(System.in);
        String choice1;
        int choice2;
        
        //Premenu
        System.out.println("Enter (1) to launch menu or any other key to exit");
        choice1 = scanner.nextLine();
        if ("1".equals(choice1)) {

            //Display Menu
            do {
                System.out.println("-----------------------------------");
                System.out.println("");
                System.out.println("Please select one of the following menu items:");
                System.out.println("(1)Capture a new series.");
                System.out.println("(2)Search for a series.");
                System.out.println("(3)Update series information.");
                System.out.println("(4)Delete a series.");
                System.out.println("(5)Print series report - 2025");
                System.out.println("(6)Exit Application.");
                System.out.println("");
                System.out.println("-----------------------------------");
                System.out.println("");
                
                System.out.println("Enter choice: ");
                choice2 = scanner.nextInt();
                scanner.nextLine();

                switch (choice2) {
                    case 1:
                        //Capture series
                        input.captureSeries();
                        break;
                    case 2:
                        //Search Series
                        input.searchSeries();
                        break;
                    case 3:
                        //Update series
                        input.updateSeries();
                        break;
                    case 4:
                        //Delete a series information
                        input.deleteSeries();
                        break;
                    case 5:
                        //Print out all reports of series
                        input.seriesReport();
                        break;
                    case 6:
                        input.exitSeriesProgram();
                        break;

                    default:
                        System.out.println("Inavlid, try again");
                }
            } while ("1".equals(choice1));
        } else {
            input.exitSeriesProgram();
        }
    }

}
/*REFERENCES
    Anthropic. (2024). Claude (version 2.1) [Large language model]. Personal communication. 2 September 2025. https://claude.ai
    Farrell, J. (2023). Java programming. Boston, MA: Cengage.
*/
