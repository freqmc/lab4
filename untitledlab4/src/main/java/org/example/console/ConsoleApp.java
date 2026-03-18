package org.example.console;

import org.example.core.DataProcessor;
import org.example.core.FileUtils;

import java.util.List;
import java.util.Scanner;

import static org.example.core.FileUtils.ReadFile;
import static org.example.core.DataProcessor.processData;


public class ConsoleApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите имя файла: ");
        String inputFilename = scanner.next();
        String input = ReadFile(inputFilename);
        System.out.println("Введите кол-во повторений: ");
        int n = scanner.nextInt();
        List<Integer> ans = DataProcessor.ProcessPipeline(input);
        List<Integer> output = processData(ans, n);
        System.out.println(output);

        boolean exit = false;
        while (!exit){
            System.out.println("Сохранить в файл?(да - 1, нет - 0): ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 0:
                    exit = true;
                    break;
                case 1:
                    exit = true;
                    System.out.println("Введите имя файла: ");
                    String outputFilename = scanner.next();
                    FileUtils.WriteFile(outputFilename, output);
                    break;
                default:
                    System.out.println("Неверный ввод");
                    break;
            }
        }
    }
}

