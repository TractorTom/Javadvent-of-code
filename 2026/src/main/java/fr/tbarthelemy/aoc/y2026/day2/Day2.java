package fr.tbarthelemy.aoc.y2026.day2;

import fr.tbarthelemy.aoc.common.reading.ReadInput;

import java.util.HashMap;
import java.util.Map;

import static fr.tbarthelemy.aoc.common.translating.Translating.fromCharArrayToCharacterArray;
import static fr.tbarthelemy.aoc.y2026.day1.Day1.countOccurrences;

public class Day2 {

    static void main() {
        String[] waypoints = ReadInput.read(2);
        System.out.println(solvePart1(waypoints));
        System.out.println(solvePart2(waypoints));
    }

    static int solvePart1(String[] waypoints) {
        return travel(waypoints[0].toCharArray());
    }

    static int solvePart2(String[] waypoints) {
        int distance = 0;
        Map<Character, Integer> occurrences = countOccurrences(fromCharArrayToCharacterArray(waypoints[0].toCharArray()));
        char[] revPattern = {'v', 'b', 'g', 'y', 'o'};

        distance = distance + (occurrences.containsKey('r') ? occurrences.get('r') * 6 : 0);
        int decalage = 5;
        for (char waypoint: revPattern) {
            if (occurrences.containsKey(waypoint)) {
                distance = distance + (occurrences.get(waypoint) - 1) * 6 + decalage;
                decalage = 5;
            } else {
                decalage = decalage - 1;
            }
        }
        return distance;
    }

    static int travel(char[] waypoints) {
        HashMap<Character, Integer> pattern = new HashMap<>();
        pattern.put('r', 0);
        pattern.put('o', 1);
        pattern.put('y', 2);
        pattern.put('g', 3);
        pattern.put('b', 4);
        pattern.put('v', 5);
        int distance = 0;
        for (char waypoint: waypoints) {
            if (pattern.get(waypoint) <= distance % 6) {
                distance = distance + (6 - distance % 6 + pattern.get(waypoint));
            } else {
                distance = distance + (pattern.get(waypoint) - distance % 6);
            }
        }
        return distance;
    }
}
