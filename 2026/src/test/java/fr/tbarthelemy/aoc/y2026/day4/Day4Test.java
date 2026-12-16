package fr.tbarthelemy.aoc.y2026.day4;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import org.junit.jupiter.api.Test;

import static fr.tbarthelemy.aoc.y2026.day4.Day4.solvePart1;
import static fr.tbarthelemy.aoc.y2026.day4.Day4.solvePart2;
import static org.junit.jupiter.api.Assertions.*;

class Day4Test {

    @Test
    void main() {
        //Given
        String[] barcodes1 = ReadInput.read("examples/day4-1.txt");
        String[] barcodes2 = ReadInput.read("examples/day4-2.txt");

        //When
        int nbInstr1 = solvePart1(barcodes1);

        //Then
        assertEquals(16, nbInstr1);

        //When
        int nbInstr2 = solvePart2(barcodes2);

        //Then
        assertEquals(16, nbInstr2);
    }

}