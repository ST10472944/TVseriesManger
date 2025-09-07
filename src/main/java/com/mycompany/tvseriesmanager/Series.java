package com.mycompany.tvseriesmanager;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 27788
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    // ArrayList to store series data
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    
    // Method to display main menu
    public void displayMenu() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("************");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        
        String input = scanner.nextLine();
        if ("1".equals(input)) {
            showMainMenu();
        } else {
            ExitSeriesApplication();
        }
    }
    
    // Main menu
    private void showMainMenu() {
        while (true) {
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    CaptureSeries();
                    break;
                case "2":
                    SearchSeries();
                    break;
                case "3":
                    UpdateSeries();
                    break;
                case "4":
                    DeleteSeries();
                    break;
                case "5":
                    SeriesReport();
                    break;
                case "6":
                    ExitSeriesApplication();
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    public void CaptureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("*************************");
        
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        
        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();
        
        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            
            // Validate age is a number
            if (!isNumeric(age)) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }
            
            // Validate age is between 2 and 18
            int ageValue = Integer.parseInt(age);
            if (ageValue < 2 || ageValue > 18) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
            } else {
                break;
            }
        }
        
        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();
        
        // Create new series and add to list
        SeriesModel newSeries = new SeriesModel(id, name, age, episodes);
        seriesList.add(newSeries);
        
        System.out.println("Series processed successfully!!!");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        
        String input = scanner.nextLine();
        if ("1".equals(input)) {
            showMainMenu();
        } else {
            ExitSeriesApplication();
        }
    }
    
    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String searchId = scanner.nextLine();
        
        boolean found = false;
        for (SeriesModel series : seriesList) {
            if (series.seriesId.equals(searchId)) {
                System.out.println("SERIES ID: " + series.seriesId);
                System.out.println("SERIES NAME: " + series.seriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.seriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + series.seriesNumberOfEpisodes);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Series with Series Id: " + searchId + " was not found!");
        }
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();
        if ("1".equals(input)) {
            showMainMenu();
        } else {
            ExitSeriesApplication();
        }
    }
    
    public void UpdateSeries() {
        System.out.print("Enter the series id to update: ");
        String updateId = scanner.nextLine();
        
        SeriesModel foundSeries = null;
        int index = -1;
        
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).seriesId.equals(updateId)) {
                foundSeries = seriesList.get(i);
                index = i;
                break;
            }
        }
        
        if (foundSeries == null) {
            System.out.println("Series with Series Id: " + updateId + " was not found!");
        } else {
            System.out.print("Enter the series name: ");
            String name = scanner.nextLine();
            
            String age;
            while (true) {
                System.out.print("Enter the age restriction: ");
                age = scanner.nextLine();
                
                if (!isNumeric(age)) {
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.print("Please re-enter the series age >> ");
                    continue;
                }
                
                int ageValue = Integer.parseInt(age);
                if (ageValue < 2 || ageValue > 18) {
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.print("Please re-enter the series age >> ");
                } else {
                    break;
                }
            }
            
            System.out.print("Enter the number of episodes: ");
            String episodes = scanner.nextLine();
            
            // Update the series
            SeriesModel updatedSeries = new SeriesModel(updateId, name, age, episodes);
            seriesList.set(index, updatedSeries);
            
            System.out.println("Series updated successfully!");
        }
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();
        if ("1".equals(input)) {
            showMainMenu();
        } else {
            ExitSeriesApplication();
        }
    }
    
    public void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String deleteId = scanner.nextLine();
        
        SeriesModel foundSeries = null;
        int index = -1;
        
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).seriesId.equals(deleteId)) {
                foundSeries = seriesList.get(i);
                index = i;
                break;
            }
        }
        
        if (foundSeries == null) {
            System.out.println("Series with Series Id: " + deleteId + " was not found!");
        } else {
            System.out.print("Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete: ");
            String confirmation = scanner.nextLine();
            
            if ("y".equalsIgnoreCase(confirmation)) {
                seriesList.remove(index);
                System.out.println("Series with Series Id: " + deleteId + " WAS deleted!");
            } else {
                System.out.println("Deletion cancelled.");
            }
        }
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();
        if ("1".equals(input)) {
            showMainMenu();
        } else {
            ExitSeriesApplication();
        }
    }
    
    public void SeriesReport() {
        System.out.println("Series Report - 2025");
        System.out.println("====================");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
        } else {
            for (int i = 0; i < seriesList.size(); i++) {
                SeriesModel series = seriesList.get(i);
                System.out.println("Series " + (i + 1));
                System.out.println("SERIES ID: " + series.seriesId);
                System.out.println("SERIES NAME: " + series.seriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.seriesAge);
                System.out.println("NUMBER OF EPISODES: " + series.seriesNumberOfEpisodes);
                System.out.println();
            }
        }
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();
        if ("1".equals(input)) {
            showMainMenu();
        } else {
            ExitSeriesApplication();
        }
    }
    
    public void ExitSeriesApplication() {
        System.out.println("Exiting application. Goodbye!");
        System.exit(0);
    }
    
    // Helper method to check if a string is numeric
    private boolean isNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Helper methods for testing
public void CaptureSeriesTestHelper(String id, String name, String age, String episodes) {
    SeriesModel newSeries = new SeriesModel(id, name, age, episodes);
    seriesList.add(newSeries);
}

public String SearchSeriesTestHelper(String searchId) {
    StringBuilder result = new StringBuilder();
    
    boolean found = false;
    for (SeriesModel series : seriesList) {
        if (series.seriesId.equals(searchId)) {
            result.append("SERIES ID: ").append(series.seriesId).append("\n");
            result.append("SERIES NAME: ").append(series.seriesName).append("\n");
            result.append("SERIES AGE RESTRICTION: ").append(series.seriesAge).append("\n");
            result.append("SERIES NUMBER OF EPISODES: ").append(series.seriesNumberOfEpisodes);
            found = true;
            break;
        }
    }
    
    if (!found) {
        result.append("Series with Series Id: ").append(searchId).append(" was not found!");
    }
    
    return result.toString();
}

public boolean UpdateSeriesTestHelper(String updateId, String name, String age, String episodes) {
    int index = -1;
    
    for (int i = 0; i < seriesList.size(); i++) {
        if (seriesList.get(i).seriesId.equals(updateId)) {
            index = i;
            break;
        }
    }
    
    if (index == -1) {
        return false;
    }
    
    SeriesModel updatedSeries = new SeriesModel(updateId, name, age, episodes);
    seriesList.set(index, updatedSeries);
    return true;
}

public boolean DeleteSeriesTestHelper(String deleteId, String confirmation) {
    int index = -1;
    
    for (int i = 0; i < seriesList.size(); i++) {
        if (seriesList.get(i).seriesId.equals(deleteId)) {
            index = i;
            break;
        }
    }
    
    if (index == -1) {
        return false;
    }
    
    if ("y".equalsIgnoreCase(confirmation)) {
        seriesList.remove(index);
        return true;
    }
    
    return false;
}

public boolean isAgeValid(String age) {
    if (!isNumeric(age)) {
        return false;
    }
    
    int ageValue = Integer.parseInt(age);
    return ageValue >= 2 && ageValue <= 18;
}
}