package org.example;

import java.util.List;
import static org.example.FileUtils.ReadFile;

import static org.example.DataProcessor.processData;
import static org.example.FileUtils.WriteFile;

public class Main {
    public static void main(String[] args) {
        //List<Integer> testnums = List.<Integer>of(7, 2, 3, 2, 2, 6, 5, 7, 8, 8, 3);
        List<Integer> input = ReadFile("C:\\Users\\student\\Desktop\\input.txt");
        int n = 2;
        List<Integer> test = processData(input, n);
        WriteFile("C:\\Users\\student\\Desktop\\output.txt", test);
    }



}

