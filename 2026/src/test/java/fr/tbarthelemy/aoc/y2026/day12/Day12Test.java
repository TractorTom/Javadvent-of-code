package fr.tbarthelemy.aoc.y2026.day12;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import org.junit.jupiter.api.Test;

import static fr.tbarthelemy.aoc.y2026.day12.Day12.solvePart1;
import static org.junit.jupiter.api.Assertions.*;

class Day12Test {

    @Test
    void main() {
        //Given
        String[] schematic = ReadInput.read(12, true);

        //When
        long nbSteps = solvePart1(schematic);

        //Then
        assertEquals(19472200, nbSteps);
    }
}