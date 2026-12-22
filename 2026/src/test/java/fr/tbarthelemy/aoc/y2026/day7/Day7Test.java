package fr.tbarthelemy.aoc.y2026.day7;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import org.junit.jupiter.api.Test;

import static fr.tbarthelemy.aoc.y2026.day7.Day7.solvePart1;
import static org.junit.jupiter.api.Assertions.*;

class Day7Test {

    @Test
    void main() {
        //Given
        String[] instructions = ReadInput.read(7, true);

        //When
        String coordinate = solvePart1(instructions);

        //Then
        assertEquals("10185,13797", coordinate);
    }
}