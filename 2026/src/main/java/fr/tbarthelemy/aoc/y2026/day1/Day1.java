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
        return Integer.parseInt(mci[0]) * Integer.parseInt(mci[1]) * Integer.parseInt(mci[2]);
    }

    static int solvePart2(String[] ids) {
        String[] mci = find3LeastCommonId(ids);
        return Integer.parseInt(mci[0]) * Integer.parseInt(mci[1]) * Integer.parseInt(mci[2]);
    }

    public static Map<Object, Integer> countOccurrences(Object[] ids) {
        Map<Object, Integer> idsMap = new HashMap<Object, Integer>();
        for (Object id: ids) {
            if (idsMap.containsKey(id)) {
                idsMap.put(id, idsMap.get(id) + 1);
            } else {
                idsMap.put(id, 1);
            }
        }
        return idsMap;
    }

    public static Map<String, Integer> countOccurrences(String[] ids) {
        Map<Object, Integer> objectOccurrence = countOccurrences((Object[]) ids);
        Map<String, Integer> stringOccurrence = new HashMap<String, Integer>();
        for (Map.Entry<Object, Integer> e : objectOccurrence.entrySet()) {
            stringOccurrence.put((String) e.getKey(), e.getValue());
        }
        return stringOccurrence;
    }

    public static Map<Character, Integer> countOccurrences(Character[] ids) {
        Map<Object, Integer> objectOccurrence = countOccurrences((Object[]) ids);
        Map<Character, Integer> characterOccurrence = new HashMap<Character, Integer>();
        for (Map.Entry<Object, Integer> e : objectOccurrence.entrySet()) {
            characterOccurrence.put((Character) e.getKey(), e.getValue());
        }
        return characterOccurrence;
    }

    static String[] find3MostCommonId(String[] ids) {
        Map<String, Integer> occurrences = countOccurrences(ids);
        String[] mostCommonIds = new String[3];
        String newId;
        for (int k = 0; k < 3; k++) {
            newId = findMostCommonId(occurrences);
            mostCommonIds[k] = newId;
            occurrences.remove(newId);
        }
        return mostCommonIds;
    }

    static String findMostCommonId(Map<String, Integer> occurrences) {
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
        Map<String, Integer> occurrences = countOccurrences(ids);
        String[] leastCommonIds = new String[3];
        String newId;
        for (int k = 0; k < 3; k++) {
            newId = findLeastCommonId(occurrences);
            leastCommonIds[k] = newId;
            occurrences.remove(newId);
        }
        return leastCommonIds;
    }

    static String findLeastCommonId(Map<String, Integer> occurrences) {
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
