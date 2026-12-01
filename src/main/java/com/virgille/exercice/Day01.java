package com.virgille.exercice;

import com.virgille.Solution;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day01 implements Solution {
    @Override
    public String part1(List<String> input) {
        Map<Integer, Integer> commonId = new HashMap<>();
        for (String string : input) {
            int id;
            if(string.isBlank())continue;
                id=Integer.parseInt(string);
                commonId.merge(id, 1, Integer::sum);
        }
        long resultat = commonId.entrySet().stream()
        .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
        .limit(3)
        .mapToLong(Map.Entry::getKey)
        .reduce(1L, (a, b) -> a * b);
        return String.valueOf(resultat);
    }

    @Override
    public String part2(List<String> input) {
        Map<Integer, Integer> commonId = new HashMap<>();
        for (String string : input) {
            int id;
            if(string.isBlank())continue;
                id=Integer.parseInt(string);
                commonId.merge(id, 1, Integer::sum);
        }
        long resultat = commonId.entrySet().stream()
        .sorted(Map.Entry.comparingByValue())
        .limit(3)
        .mapToLong(Map.Entry::getKey)
        .reduce(1L, (a, b) -> a * b);
        return String.valueOf(resultat);
    }
}
