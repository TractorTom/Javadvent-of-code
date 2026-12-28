package fr.tbarthelemy.aoc.y2026.day11;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import org.junit.jupiter.api.Test;

import static fr.tbarthelemy.aoc.y2026.day11.Day11.solvePart1;
import static fr.tbarthelemy.aoc.y2026.day11.Day11.solvePart2;
import static org.junit.jupiter.api.Assertions.*;

class Day11Test {

    @Test
    void main() {
        //Given
        String[] software = ReadInput.read(11, true);

        //When
        long nbLocations = solvePart1(software);

        //Then
        assertEquals(3545, nbLocations);

        //When
        long nbLocations2 = solvePart2(software);

        //Then
        assertEquals(40, nbLocations2);
    }
}
