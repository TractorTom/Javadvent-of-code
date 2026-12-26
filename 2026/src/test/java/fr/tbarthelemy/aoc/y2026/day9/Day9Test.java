package fr.tbarthelemy.aoc.y2026.day9;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import org.junit.jupiter.api.Test;

import static fr.tbarthelemy.aoc.y2026.day9.Day9.solvePart1;
import static fr.tbarthelemy.aoc.y2026.day9.Day9.solvePart2;
import static org.junit.jupiter.api.Assertions.*;

class Day9Test {

    @Test
    void main() {
        //Given
        String[] mainboard1 = ReadInput.read("examples/day9-1.txt");
        String[] mainboard2 = ReadInput.read("examples/day9-2.txt");
        String[] mainboard3 = ReadInput.read("examples/day9-3.txt");
        String[] mainboard4 = ReadInput.read("examples/day9-4.txt");
        String[] mainboard5 = ReadInput.read("examples/day9-5.txt");

        //When
        long printingTime1 = solvePart1(mainboard1);
        long printingTime2 = solvePart1(mainboard2);
        long printingTime3 = solvePart1(mainboard3);

        //Then
        assertEquals(290521, printingTime1);
        assertEquals(50104, printingTime2);
        assertEquals(1853455, printingTime3);

        //When
        long printingTime4 = solvePart2(mainboard4);
        long printingTime5 = solvePart2(mainboard5);

        //Then
        assertEquals(662985, printingTime4);
        assertEquals(2663193, printingTime5);
    }

}