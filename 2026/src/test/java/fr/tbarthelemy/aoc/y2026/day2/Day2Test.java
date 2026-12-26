package fr.tbarthelemy.aoc.y2026.day2;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import org.junit.jupiter.api.Test;

import static fr.tbarthelemy.aoc.y2026.day2.Day2.solvePart1;
import static fr.tbarthelemy.aoc.y2026.day2.Day2.solvePart2;
import static org.junit.jupiter.api.Assertions.*;

class Day2Test {

    @Test
    void main() {
        //Given
        String[] waypoints1 = ReadInput.read("examples/day2-1.txt");
        String[] waypoints2 = ReadInput.read("examples/day2-2.txt");
        String[] waypoints3 = ReadInput.read("examples/day2-3.txt");
        String[] waypoints4 = ReadInput.read("examples/day2-4.txt");
        String[] waypoints5 = ReadInput.read("examples/day2-5.txt");
        String[] waypoints6 = ReadInput.read("examples/day2-6.txt");
        String[] waypoints7 = ReadInput.read("examples/day2-7.txt");

        //When
        int distance1 = solvePart1(waypoints1);
        int distance2 = solvePart1(waypoints2);
        int distance3 = solvePart1(waypoints3);

        //Then
        assertEquals(11, distance1);
        assertEquals(30, distance2);
        assertEquals(35, distance3);

        //When
        int distance4 = solvePart2(waypoints4);
        int distance5 = solvePart2(waypoints5);
        int distance6 = solvePart2(waypoints6);
        int distance7 = solvePart2(waypoints7);

        //Then
        assertEquals(32, distance4);
        assertEquals(33, distance5);
        assertEquals(55, distance6);
        assertEquals(103, distance7);
    }

}