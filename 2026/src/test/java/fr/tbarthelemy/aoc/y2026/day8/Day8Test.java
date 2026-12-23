package fr.tbarthelemy.aoc.y2026.day8;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import org.junit.jupiter.api.Test;

import static fr.tbarthelemy.aoc.y2026.day8.Day8.solvePart1;
import static fr.tbarthelemy.aoc.y2026.day8.Day8.solvePart2;
import static org.junit.jupiter.api.Assertions.*;

class Day8Test {

    @Test
    void main() {
        //Given
        String[] parameters = ReadInput.read(8, true);

        //When
        String password = solvePart1(parameters);

        //Then
        assertEquals("dceacbed", password);

        //When
        String password2 = solvePart2(parameters);

        //Then
        assertEquals("edebcaac", password2);
    }
}
