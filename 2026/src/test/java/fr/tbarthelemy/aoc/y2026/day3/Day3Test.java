package fr.tbarthelemy.aoc.y2026.day3;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import org.junit.jupiter.api.Test;

import static fr.tbarthelemy.aoc.y2026.day3.Day3.solvePart1;
import static fr.tbarthelemy.aoc.y2026.day3.Day3.solvePart2;
import static org.junit.jupiter.api.Assertions.*;

class Day3Test {

    @Test
    void main() {
        //Given
        String[] forest1 = ReadInput.read("examples/day3-1.txt");
        String[] forest2 = ReadInput.read("examples/day3-2.txt");
        String[] forest3 = ReadInput.read("examples/day3-3.txt");
        String[] forest4 = ReadInput.read("examples/day3-4.txt");
        String[] forest5 = ReadInput.read("examples/day3-5.txt");
        String[] forest6 = ReadInput.read("examples/day3-6.txt");
        String[] forest7 = ReadInput.read("examples/day3-7.txt");
        String[] forest8 = ReadInput.read("examples/day3-8.txt");
        String[] forest9 = ReadInput.read("examples/day3-9.txt");
        String[] forest10 = ReadInput.read("examples/day3-10.txt");
        String[] forest11 = ReadInput.read("examples/day3-11.txt");
        String[] forest12 = ReadInput.read("examples/day3-12.txt");
        String[] forest13 = ReadInput.read("examples/day3-13.txt");
        String[] forest14 = ReadInput.read("examples/day3-14.txt");
        String[] forest15 = ReadInput.read("examples/day3-15.txt");
        String[] forest16 = ReadInput.read("examples/day3-16.txt");
        String[] forest17 = ReadInput.read("examples/day3-17.txt");

        //When
        int nbSquare1 = solvePart1(forest1);
        int nbSquare2 = solvePart1(forest2);
        int nbSquare3 = solvePart1(forest3);
        int nbSquare4 = solvePart1(forest4);
        int nbSquare5 = solvePart1(forest5);
        int nbSquare6 = solvePart1(forest6);
        int nbSquare7 = solvePart1(forest7);
        int nbSquare8 = solvePart1(forest8);
        int nbSquare9 = solvePart1(forest9);
        int nbSquare10 = solvePart1(forest10);

        //Then
        assertEquals(1, nbSquare1);
        assertEquals(1, nbSquare2);
        assertEquals(1, nbSquare3);
        assertEquals(1, nbSquare4);
        assertEquals(2, nbSquare5);
        assertEquals(2, nbSquare6);
        assertEquals(2, nbSquare7);
        assertEquals(2, nbSquare8);
        assertEquals(5, nbSquare9);
        assertEquals(30, nbSquare10);

        //When
        int nbSquare1P2 = solvePart2(forest1);
        int nbSquare11 = solvePart2(forest11);
        int nbSquare12 = solvePart2(forest12);
        int nbSquare13 = solvePart2(forest13);
        int nbSquare14 = solvePart2(forest14);
        int nbSquare15 = solvePart2(forest15);
        int nbSquare16 = solvePart2(forest16);
        int nbSquare17 = solvePart2(forest17);

        //Then
        assertEquals(1, nbSquare1P2);
        assertEquals(1, nbSquare11);
        assertEquals(1, nbSquare12);
        assertEquals(1, nbSquare13);
        assertEquals(6, nbSquare14);
        assertEquals(6, nbSquare15);
        assertEquals(5, nbSquare16);
        assertEquals(196, nbSquare17);
    }

}