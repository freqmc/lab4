package org.example.core;

import java.util.*;

public class DataProcessor {
    public static List<Integer> processData(List<Integer> list, int n) {
        List<Integer> result = new ArrayList<>();
        // Реализация

        for (Integer i = 0; i<list.size(); i++) {
            boolean inResult = false;
            for(Integer povtor: result){
                if (povtor == list.get(i)){
                    inResult = true;
                }
            }
            if ((Collections.frequency(list, list.get(i)) >= n)&&(inResult == false) ){
                result.add(list.get(i));
            }

        }
        return result;
    }

    public static List<Integer> ProcessPipeline(String list){
        if (list == null || list.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String cleaned = list.trim().replaceAll("^[,\\s]+|[,\\s]+$", "");

        if (cleaned.isEmpty()) {
            return new ArrayList<>();
        }

        String[] parts = cleaned.split("[,\\s]+");
        List<Integer> formatList = new ArrayList<>();
        for (String part : parts) {
            try {
                formatList.add(Integer.parseInt(part));
            } catch (NumberFormatException e) {
                System.out.println("Проверьте файл c вводными данными, там ошибки: " + part);
            }
        }
        return formatList;
    }
}
