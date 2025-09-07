package com.mycompany.tvseriesmanager;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 27788
 */
import com.mycompany.tvseriesmanager.Series;
import java.util.Scanner;

public class TVSeriesApp {
    public static void main(String[] args) {
        // Create a Scanner for input
        Scanner inputScanner = new Scanner(System.in);
        
        System.out.println("LATEST SERIES - 2025");
        System.out.println("************");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        
        // Get input from user
        String choice = inputScanner.nextLine();
        
        if ("1".equals(choice)) {
            Series seriesManager = new Series();
            seriesManager.displayMenu();
        } else {
            System.out.println("Exiting application. Goodbye!");
        }
    }
}