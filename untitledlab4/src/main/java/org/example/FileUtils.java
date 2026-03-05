package org.example;

import java.io.*;
import java.util.List;

public class FileUtils {
    public static List<String> ReadFile(String filename){
        BufferedReader reader;
        List<String> Fileline = null;
        try {
            reader = new BufferedReader(new FileReader(filename));
            String line = reader.readLine();

            while ((line = reader.readLine()) != null) {
                Fileline = List.of(line.split(","));
                // read next line
            }

            reader.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return Fileline;
    }
    public static void WriteFile(String filePath, List<Integer> output) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(output.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

