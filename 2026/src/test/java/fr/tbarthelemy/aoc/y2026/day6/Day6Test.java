package fr.tbarthelemy.aoc.y2026.day6;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import org.junit.jupiter.api.Test;

import static fr.tbarthelemy.aoc.y2026.day6.Day6.solvePart1;
import static fr.tbarthelemy.aoc.y2026.day6.Day6.solvePart2;
import static org.junit.jupiter.api.Assertions.*;

class Day6Test {

    @Test
    void main() {
        //Given
        String[] instructions = ReadInput.read(6, true);

        //When
        int middle = solvePart1(instructions);

        //Then
        assertEquals(6, middle);

        //When
        String coord = solvePart2(instructions, new int[]{11, 20}, new int[]{10, 22}, new int[]{12, 20}, "7");

        //Then
        assertEquals("12,22", coord);
    }
}