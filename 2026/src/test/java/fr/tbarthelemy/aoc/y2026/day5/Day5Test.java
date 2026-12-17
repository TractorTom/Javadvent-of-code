package fr.tbarthelemy.aoc.y2026.day5;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import org.junit.jupiter.api.Test;

import static fr.tbarthelemy.aoc.y2026.day5.Day5.solvePart1;
import static fr.tbarthelemy.aoc.y2026.day5.Day5.solvePart2;
import static org.junit.jupiter.api.Assertions.*;

class Day5Test {

    @Test
    void main() {
        //Given
        String[] buttons = ReadInput.read(5, true);

        //When
        int sum = solvePart1(buttons);

        //Then
        assertEquals(4268, sum);

        //When
        int nbInstr2 = solvePart2(buttons);

        //Then
        assertEquals(35332647, nbInstr2);
    }
}