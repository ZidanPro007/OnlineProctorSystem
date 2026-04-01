/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onlineproctorsystem;

import java.io.*;
import java.util.*;

public class ResultManager {

    // Existing method to save result (keep as is)
    public static void saveResult(String name, int score, String status) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("results.txt", true))) {
            writer.write(name + "," + score + "," + status);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // New method to remove a student's result from results.txt
    public static void removeStudentResult(String studentName) {
        File file = new File("results.txt");
        if (!file.exists()) return;

        try {
            List<String> lines = new ArrayList<>();
            // Read all lines except those matching studentName
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.startsWith(studentName + ",")) {
                        lines.add(line);
                    }
                }
            }

            // Overwrite file with filtered lines
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
                for (String l : lines) {
                    writer.write(l);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


