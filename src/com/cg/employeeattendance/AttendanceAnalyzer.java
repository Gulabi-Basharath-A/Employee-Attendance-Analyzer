package com.cg.employeeattendance;
 
import java.time.LocalDate;
import java.util.*;
 
/**
* Performs aggregation and analysis on a list of attendance record object 
* This class also contains an inner helper(EmployeeSummary to store per-employee counts 
* AttendanceAnalyzer - aggregates AttendanceRecord objects and provides queries:
*  - getAllEmployeeSummaries()
*  - getEmployeeSummary(name)
*  - getLowAttendance(thresholdPercent)
*  - getDayWithMaxAbsences()
*/
public class AttendanceAnalyzer {
 
    // Map employeeName -> EmployeeSummary (present/absent/leave/total)
	//Stores employee name as key and employee summary object as value--helps in quickly grouping attendance by employee
    private final Map<String, EmployeeSummary> employeeMap = new HashMap<>();
 
    // Map date -> count of absences on that date
    private final Map<LocalDate, Integer> absencesByDate = new HashMap<>();
 
    /**
     * Construct the analyzer and aggregate provided records.
     *
     * @param records list of AttendanceRecord objects
     * Null-safe: if records is null, simply produces empty aggregates.
     */
    public AttendanceAnalyzer(List<AttendanceRecord> records) {
        if (records == null) return;
        for (AttendanceRecord r : records) {
            String key = r.getEmployeeName().trim();
            if (key.isEmpty()) continue;
 
            // get-or-create summary
            EmployeeSummary summary = employeeMap.computeIfAbsent(key, EmployeeSummary::new);
            summary.addStatus(r.getStatus());
 
            // count absences per date
            if ("absent".equalsIgnoreCase(r.getStatus())) {
                absencesByDate.merge(r.getDate(), 1, Integer::sum);
            }
        }
    }
 
    /** Return all aggregated employee summaries (present/absent/leave counts). */
    public Collection<EmployeeSummary> getAllEmployeeSummaries() {
        return employeeMap.values();
    }
 
    /** Lookup a specific employee by name (exact match after trim). */
    public EmployeeSummary getEmployeeSummary(String name) {
        if (name == null) return null;
        return employeeMap.get(name.trim());
    }
 
    /** Return employee summaries whose attendance percent is below threshold. */
    public List<EmployeeSummary> getLowAttendance(double thresholdPercent) {
        List<EmployeeSummary> low = new ArrayList<>();
        for (EmployeeSummary s : employeeMap.values()) {
            if (s.getAttendancePercent() < thresholdPercent) {
                low.add(s);
            }
        }
        return low;
    }
 
    /** Return the date with the maximum absences, or null if none. 
     * Returns a Map.Entry<LocalDate,Integer>
     * with the date and count, or null if there is no absence data.
     */
    public Map.Entry<LocalDate, Integer> getDayWithMaxAbsences() {
        Map.Entry<LocalDate, Integer> maxEntry = null;
        for (Map.Entry<LocalDate, Integer> e : absencesByDate.entrySet()) {
            if (maxEntry == null || e.getValue().intValue() > maxEntry.getValue().intValue()) {
                maxEntry = e;
            }
        }
        return maxEntry;
    }
 
 
    // ---------------------------
    // Private helper class
    // ---------------------------
    /**
     * EmployeeSummary stores aggregated counters for one employee.
     * Kept private and inner to respect the 4-file requirement.
     */
    public static class EmployeeSummary {
        private final String name;
        private int present;
        private int absent;
        private int leave;
        private int totalDays;
 
        public EmployeeSummary(String name) {
            this.name = name;
        }
        
        /**
         * Update counters based on a status string (case-insensitive).
         * Accepts "present", "absent", "leave". Unknown statuses increment totalDays but are ignored otherwise.
         */
 
        public void addStatus(String status) {
            totalDays++; //counts every records(present/absent/leave)
            if (status == null) return;
            String s = status.trim().toLowerCase();
            if ("present".equals(s)) present++;
            else if ("absent".equals(s)) absent++;
            else if ("leave".equals(s)) leave++;
            // other values ignored
        }
 
        // Getters
        public String getName() { return name; }
        public int getPresent() { return present; }
        public int getAbsent() { return absent; }
        public int getLeave() { return leave; }
        public int getTotalDays() { return totalDays; }
 
        public double getAttendancePercent() {
            if (totalDays == 0) return 0.0;
            return (present * 100.0) / totalDays;
        }
    }
}