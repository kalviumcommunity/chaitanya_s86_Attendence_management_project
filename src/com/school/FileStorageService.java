package com.school;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorageService {
    
    public void saveToFile(List<? extends Storable> items, String filename) {
        if (items == null || filename == null) {
            return;
        }
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Storable item : items) {
                writer.println(item.toDataString());
            }
        } catch (IOException e) {
            System.err.println("Error saving to file " + filename + ": " + e.getMessage());
        }
    }

    public List<String> loadFromFile(String filename) {
        List<String> lines = new ArrayList<>();
        if (filename == null) {
            return lines;
        }
        
        File file = new File(filename);
        if (!file.exists()) {
            return lines;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading from file " + filename + ": " + e.getMessage());
        }
        
        return lines;
    }

    public void appendToFile(String data, String filename) {
        if (data == null || filename == null) {
            return;
        }
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename, true))) {
            writer.println(data);
        } catch (IOException e) {
            System.err.println("Error appending to file " + filename + ": " + e.getMessage());
        }
    }

    public void saveStringsToFile(List<String> lines, String filename) {
        if (lines == null || filename == null) {
            return;
        }
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (String line : lines) {
                writer.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error saving to file " + filename + ": " + e.getMessage());
        }
    }
}

