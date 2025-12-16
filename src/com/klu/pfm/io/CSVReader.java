 package com.klu.pfm.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {
//main link with finance service
    // Reads a CSV file and returns each line as a list of strings
    public static List<String[]> read(String filePath) {
        List<String[]> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] values = line.split(","); // split by comma
                data.add(values);
            }
        } catch (Exception e) {
            System.out.println("Error reading CSV: " + e.getMessage());
        }
        return data;
    }
}