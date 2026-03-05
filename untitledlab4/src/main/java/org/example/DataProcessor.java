package org.example;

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
    public InprocessPipeline(String[])
}
