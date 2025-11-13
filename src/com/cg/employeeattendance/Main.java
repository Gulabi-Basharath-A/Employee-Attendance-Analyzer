package com.cg.employeeattendance;
 
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
 
/**
* Entry point for the Attendance Analyzer.
* This class handels:
* -Taking folder path from user
* -Reading csv files using AttendanceParser
* -Analyzing attendance using AtendanceAnalyzer
* -Displaying menu and results on console
*/
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        // Ask the user to enter the folder path where .csv files are stored 
        System.out.print("Enter directory path containing CSV files: ");
        String dir = sc.nextLine().trim();
 
        List<AttendanceRecord> records;
        try {
        	// parse all files from the given directory
            records = AttendanceParser.parseDirectory(dir);
        } catch (IOException e) {
        	//handels file reading errors such as missing file,no permission,etc.
            System.err.println("I/O error while reading CSV files: " + e.getMessage());
            sc.close();
            return;
        } catch (IllegalArgumentException ia) {
        	//handels invalid path error
            System.err.println("Invalid directory: " + ia.getMessage());
            sc.close();
            return;
        }
           //if no records were read from csv files, stop execution 
        if (records.isEmpty()) {
            System.out.println("No attendance records found in the provided directory.");
            sc.close();
            return;
        }
        
        //analyzer object created to process attendance  data
        AttendanceAnalyzer analyzer = new AttendanceAnalyzer(records);
        boolean running = true; // used to repeat menu until user chooses Exit
 
        while (running) {
            System.out.println("\n===== Attendance Analyzer Menu =====");
            System.out.println("1. Show Overall Attendance Summary");
            System.out.println("2. Show Attendance of a Specific Employee");
            System.out.println("3. Show Employees with Low Attendance (<75%)");
            System.out.println("4. Show Day with Maximum Absences");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
 
            String choice = sc.nextLine().trim();
            switch (choice) {
            // summary of all report - case1
                case "1":
                    System.out.printf("%-20s %8s %8s %8s %12s%n", "Employee", "Present", "Absent", "Leave", "Attendance%");
                    System.out.println("----------------------------------------------------------------");
                    // loop through all employee and print their summary
                    for (AttendanceAnalyzer.EmployeeSummary e : analyzer.getAllEmployeeSummaries()) {
                        System.out.printf("%-20s %8d %8d %8d %11.1f%%%n",
                                e.getName(), e.getPresent(), e.getAbsent(), e.getLeave(), e.getAttendancePercent());
                    }
                    break;
                    // specific employee attendance -case2
                case "2":
                    System.out.print("Enter employee name: ");
                    String name = sc.nextLine().trim();
                    //fetch summary for the given employee
                    AttendanceAnalyzer.EmployeeSummary ea = analyzer.getEmployeeSummary(name);
                    if (ea == null) {
                        System.out.println("No data found for employee: " + name);
                    } else {
                    	//Display individual employe data
                        System.out.println("Employee: " + ea.getName());
                        System.out.println("Present : " + ea.getPresent());
                        System.out.println("Absent  : " + ea.getAbsent());
                        System.out.println("Leave   : " + ea.getLeave());
                        System.out.printf("Attendance%% : %.1f%%%n", ea.getAttendancePercent());
                    }
                    break;
                    
                    // attendance below 75% -case 3
                case "3":
                    List<AttendanceAnalyzer.EmployeeSummary> low = analyzer.getLowAttendance(75.0);
                    if (low.isEmpty()) {
                        System.out.println("No employees below 75% attendance.");
                    } else {
                        System.out.println("Employees below 75% attendance:");
                        for (AttendanceAnalyzer.EmployeeSummary e : low) {
                            System.out.printf(" - %s (%.1f%%)%n", e.getName(), e.getAttendancePercent());
                        }
                    }
                    break;
                    //maximum absent by date --case 4
                case "4":
                    Map.Entry<LocalDate, Integer> entry = analyzer.getDayWithMaxAbsences();
                    if (entry == null) {
                        System.out.println("No absence data available.");
                    } else {
                        System.out.printf("Date %s had the most absences: %d employees%n", entry.getKey(), entry.getValue());
                    }
                    break;
 
                case "5":
                    running = false; //stop loop
                    System.out.println("Exiting. Goodbye!");
                    break;
 
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }
 
        sc.close(); 
    }
}