package com.cg.employeeattendance;
 
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
 
/**
* Reads all .csv files from a directory and returns AttendanceRecord list. uses bufferedreader
* This version uses a single-parameter parseDirectory(String dirPath).
*/
public class AttendanceParser {
 
    private static final DateTimeFormatter[] DATE_FORMATS = {
            DateTimeFormatter.ofPattern("M/d/yyyy"),
            DateTimeFormatter.ofPattern("yyyy-MM-dd"),
            DateTimeFormatter.ofPattern("d/M/yyyy") // optional additional format
    };
 
    /**
     * Parse all .csv files in the provided directory path and return a list
     * of AttendanceRecord objects.
     *
     * @param dirPath absolute or relative path to folder containing CSV files
     * @return list of attendance records
     * @throws IOException if reading the directory or files fails
     */
    public static List<AttendanceRecord> parseDirectory(String dirPath) throws IOException {
        List<AttendanceRecord> records = new ArrayList<>();
        Path dir = Paths.get(dirPath);
 
        if (!Files.isDirectory(dir)) {
            throw new IllegalArgumentException("Provided path is not a directory: " + dirPath);
        }
 
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir, "*.csv")) {
            for (Path file : stream) {
                parseFile(file, records);
            }
        }
 
        return records;
    }
 
    // Read a single CSV file line-by-line and append AttendanceRecord objects to out
    private static void parseFile(Path file, List<AttendanceRecord> out) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;                       // skip blank
                if (line.toLowerCase().startsWith("date")) continue; // skip header
 
                String[] parts = line.split(",", -1);
                if (parts.length < 3) continue; // skip malformed rows
 
                String dateStr = parts[0].trim();
                String name = parts[1].trim();
                String status = parts[2].trim();
 
                LocalDate date = parseDate(dateStr);
                if (date == null) continue; // skip unparseable date
 
                out.add(new AttendanceRecord(date, name, status));
            }
        }
    }
 
    // Try multiple date formats; return null if none match
    private static LocalDate parseDate(String input) {
        if (input == null || input.isEmpty()) return null;
        for (DateTimeFormatter fmt : DATE_FORMATS) {
            try {
                return LocalDate.parse(input, fmt);
            } catch (Exception ignored) { }
        }
        // final fallback: ISO
        try {
            return LocalDate.parse(input);
        } catch (Exception ignored) { }
        return null;
    }
}