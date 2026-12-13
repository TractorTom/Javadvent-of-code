package fr.tbarthelemy.aoc.y2026.day1;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import java.util.HashMap;
import java.util.Map;

public class Day1 {

    static void main() {
        String[] ids = ReadInput.read(1);
        int gizmosContraptionsApparatuses = solvePart1(ids);
        System.out.println(gizmosContraptionsApparatuses);

        int thingamabobsThingamajigsScrews = solvePart2(ids);
        System.out.println(thingamabobsThingamajigsScrews);
    }

    static int solvePart1(String[] ids) {
        String[] mci = find3MostCommonId(ids);
        return (int) (Integer.parseInt(mci[0]) * Integer.parseInt(mci[1]) * Integer.parseInt(mci[2]));
    }
    static int solvePart2(String[] ids) {
        String[] mci = find3LeastCommonId(ids);
        return (int) (Integer.parseInt(mci[0]) * Integer.parseInt(mci[1]) * Integer.parseInt(mci[2]));
    }

    static HashMap<String, Integer> countOccurrences(String[] ids) {
        HashMap<String, Integer> idsMap = new HashMap<String, Integer>();
        for (int k = 0; k < ids.length; k++) {
            if (idsMap.containsKey(ids[k])) {
                idsMap.put(ids[k], idsMap.get(ids[k]) + 1);
            } else {
                idsMap.put(ids[k], 1);
            }
        }
        return idsMap;
    }

    static String[] find3MostCommonId(String[] ids) {
        HashMap<String, Integer> occurrences = countOccurrences(ids);
        String[] mostCommonIds = new String[3];
        String newId;
        for (int k = 0; k < 3; k++) {
            newId = findMostCommonId(occurrences);
            mostCommonIds[k] = newId;
            occurrences.remove(newId);
        }
        return mostCommonIds;
    }

    String findMostCommonId(String[] ids) {
        HashMap<String, Integer> occurrences = countOccurrences(ids);
        return findMostCommonId(occurrences);
    }

    static String findMostCommonId(HashMap<String, Integer> occurrences) {
        int recordValue = 0;
        String recordId = "Hey";

        for (Map.Entry<String, Integer> e : occurrences.entrySet()) {
            if (e.getValue() > recordValue) {
                recordValue = e.getValue();
                recordId = e.getKey();
            }
        }
        return recordId;
    }

    static String[] find3LeastCommonId(String[] ids) {
        HashMap<String, Integer> occurrences = countOccurrences(ids);
        String[] leastCommonIds = new String[3];
        String newId;
        for (int k = 0; k < 3; k++) {
            newId = findLeastCommonId(occurrences);
            leastCommonIds[k] = newId;
            occurrences.remove(newId);
        }
        return leastCommonIds;
    }

    String findLeastCommonId(String[] ids) {
        HashMap<String, Integer> occurrences = countOccurrences(ids);
        return findLeastCommonId(occurrences);
    }

    static String findLeastCommonId(HashMap<String, Integer> occurrences) {
        int recordValue = 0;
        String recordId = "Hey";

        for (Map.Entry<String, Integer> e : occurrences.entrySet()) {
            if (recordValue == 0 || e.getValue() < recordValue) {
                recordValue = e.getValue();
                recordId = e.getKey();
            }
        }
        return recordId;
    }
}
