# Employee Attendance Analyzer (Core Java)
- This project is a simple Attendance Analyzer built using Core Java.
- It reads attendance data from CSV files, processes it, and shows useful reports like total presents, absents, leaves, low-attendance employees, and the day with the highest absences.
- I designed the project using basic OOP principles like classes, objects, encapsulation, and separation of responsibilities.
## What the Project Does
- Reads multiple CSV files from a folder
- Converts each row into a Java object
- **Calculates:** 
   - Present days
   - Absent days
   - Leave days
   - Attendance percentage
- Shows employees with attendance below 75%
- Finds the date with the maximum absences
- Displays everything through a simple menu on the console
## Project Structure
 
This is the folder and class structure of the Employee Attendance Analyzer project:
 
```
EmployeeAttendanceAnalyzer/
│
├── csv-files/
│     ├── January.csv
│     ├── February.csv
│     └── March.csv
│
└── src/
      └── com/
          └── cg/
              └── employeeattendance/
                  ├── Main.java
                  ├── AttendanceRecord.java
                  ├── AttendanceParser.java
                  └── AttendanceAnalyzer.java
```
 

## What each file does:
- **Main.java**
    - Handles the menu and interacts with the analyzer to show reports.
- **AttendanceRecord.java**
    - Represents a single attendance entry (date, employee, status).
- **AttendanceParser.java**
   - Reads CSV files using BufferedReader and creates AttendanceRecord objects.
- **AttendanceAnalyzer.java**
   - Uses Maps to calculate present/absent/leave counts and attendance percentage.
## How the Application Works
- The parser reads all CSV files from the folder.
- Each row becomes an AttendanceRecord object.
- The analyzer processes all records and calculates totals for each employee.
- The Main class displays all results using a simple menu.
## Tech Used
- Core Java
- BufferedReader (file reading)
- Collections Framework (Map, List)
- LocalDate / DateTimeFormatter
- Eclipse IDE
## How to Run
- Open the project in Eclipse
- Run Main.java
- Enter the folder path where your CSV files are stored
- Use the menu to view attendance summaries

 
