/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.assignment1;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author jeanl
 */
public class SeriesModel {
    private ArrayList<String> idList = new ArrayList<>();
    private ArrayList<String> nameList = new ArrayList<>();
    private ArrayList<Integer> ageList = new ArrayList<>();
    private ArrayList<String> episodeList = new ArrayList<>();
    Scanner input = new Scanner(System.in);

    //set and Get methods
    public ArrayList<String> getIdList() {
        return idList;
    }

    public void setIdList(ArrayList<String> idList) {
        this.idList = idList;
    }

    public ArrayList<String> getNameList() {
        return nameList;
    }

    public void setNameList(ArrayList<String> nameList) {
        this.nameList = nameList;
    }

    public ArrayList<Integer> getAgeList() {
        return ageList;
    }

    public void setAgeList(ArrayList<Integer> ageList) {
        this.ageList = ageList;
    }

    public ArrayList<String> getEpisodeList() {
        return episodeList;
    }

    public void setEpisodeList(ArrayList<String> episodeList) {
        this.episodeList = episodeList;
    }

    public Scanner getInput() {
        return input;
    }

    public void setInput(Scanner input) {
        this.input = input;
    }
    
    //Ask and store series into array
    public String captureSeries() {
        System.out.print("What is the series ID? ");
        String id = input.nextLine();
        idList.add(id);
        
        int ageRestriction;
        while (true) {
            System.out.print("What is the age restriction (between 2 and 18)? ");
            ageRestriction = input.nextInt();
            input.nextLine(); // clear the scanner
            
            if (ageRestriction >= 2 && ageRestriction <= 18) {
                System.out.println("Good! Age restriction saved.");
                ageList.add(ageRestriction);
                break; // exit the loop
            } else {
                System.out.println("That age is not valid! Try again.");
            }
        }
        
        System.out.print("What is the series name? ");
        String seriesName = input.nextLine();
        nameList.add(seriesName);
        
        System.out.print("How many episodes does it have? ");
        String numberOfEpisodes = input.nextLine();
        episodeList.add(numberOfEpisodes);
        
        System.out.println("Series added successfully!");
        return id;
    }
    //search for inputted series
    public void searchSeries() {
        System.out.print("What series ID do you want to find? ");
        String searchId = input.nextLine();
        
        int position = idList.indexOf(searchId);
        
        if (position != -1) {
            System.out.println("=====================================");
            System.out.println("Found it! Here are the details:");
            System.out.println("ID: " + idList.get(position));
            System.out.println("Name: " + nameList.get(position));
            System.out.println("Age restriction: " + ageList.get(position));
            System.out.println("Number of episodes: " + episodeList.get(position));
            System.out.println("=====================================");
        } else {
            System.out.println("Sorry, I couldn't find a series with ID: " + searchId);
        }
    }
    //Update the info of a series
    public void updateSeries() {
        System.out.print("Which series ID do you want to update? ");
        String updateId = input.nextLine();
        
        int position = idList.indexOf(updateId);
        
        if (position != -1) {
            System.out.print("What is the new name? ");
            String newName = input.nextLine();
            nameList.set(position, newName);
            
            System.out.print("What is the new age restriction? ");
            Integer newAge = input.nextInt();
            input.nextLine(); // clear the scanner
            ageList.set(position, newAge);
            
            System.out.print("What is the new number of episodes? ");
            String newEpisodes = input.nextLine();
            episodeList.set(position, newEpisodes);
            
            System.out.println("Series updated successfully!");
            
        } else {
            System.out.println("Sorry, I couldn't find a series with ID: " + updateId);  
        }  
    }
    //delete all information for a series
    public void deleteSeries() {
        System.out.print("Which series ID do you want to delete? ");
        String deleteId = input.nextLine();
        
        int position = idList.indexOf(deleteId);
        
        if (position != -1) {
            System.out.print("Are you sure you want to delete series " + deleteId + "? Type 'y' to confirm: ");
            String confirmation = input.nextLine();
            
            if (confirmation.equals("y")) {
                idList.remove(position);
                nameList.remove(position);
                ageList.remove(position);
                episodeList.remove(position);
                
                System.out.println("Series " + deleteId + " was deleted successfully!");  
            } else {
                System.out.println("Delete cancelled.");
            }
        } else {
            System.out.println("Sorry, I couldn't find a series with ID: " + deleteId);
        }
    }
    //displays all series information
    public void seriesReport() {
        if (idList.size() == 0) {
            System.out.println("There are no series in the system yet.");
            return; 
        }
        
        System.out.println("=====================================");
        System.out.println("Here are all the series in the system:");
        System.out.println("=====================================");
        
        for (int i = 0; i < idList.size(); i++) {
            System.out.println("");
            System.out.println("Series #" + (i + 1));
            System.out.println("ID: " + idList.get(i));
            System.out.println("Name: " + nameList.get(i));
            System.out.println("Age restriction: " + ageList.get(i));
            System.out.println("Number of episodes: " + episodeList.get(i)); 
            System.out.println("-------------------------------------");
        }
        System.out.println("Total series: " + idList.size());
    }
    //exit method used to clode program
    public void exitSeriesProgram() {
        System.out.println("Thank you for using the Series Manager!");
        input.close();
        System.exit(0);
    }
}