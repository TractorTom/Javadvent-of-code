package fr.tbarthelemy.aoc.y2026.day10;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import org.junit.jupiter.api.Test;

import static fr.tbarthelemy.aoc.y2026.day10.Day10.solvePart1;
import static fr.tbarthelemy.aoc.y2026.day10.Day10.solvePart2;
import static org.junit.jupiter.api.Assertions.*;

class Day10Test {

    @Test
    void main() {
        //Given
        String[] map = ReadInput.read(10, true);

        //When
        long printingTime1 = solvePart1(map);

        //Then
        assertEquals(28 * 36 * 48, printingTime1);

        //When
        long printingTime4 = solvePart2(map);

        //Then
        assertEquals(21 * 16 * 34, printingTime4);
    }

}