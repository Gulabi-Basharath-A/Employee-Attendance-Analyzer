package com.cg.employeeattendance;
import java.time.LocalDate;

/**
 * Represents a single attendance entry parsed from a CSV line.
 * Immutable simple data holder Data Transfer object (DTO).
 */


public class AttendanceRecord {
	private final LocalDate date;
	private final String employeeName;
	private final String status; //Present /Absent /Leave
	
	public AttendanceRecord(LocalDate date, String employeeName, String status) {
		this.date=date;
		this.employeeName=employeeName;
		this.status=status;
	}
	
	//Accessors
	public LocalDate getDate() {
		return date;
		}
	public String getEmployeeName() {
		return employeeName;
	}
	public String getStatus() {
		return status;
	}
	
	/**
	 * Converts the record back into csv-like text
	 * useful for debugging and printing 
	 */
	@Override
	public String toString() {
		return date + ","+ employeeName +"," + status;
	}
}
