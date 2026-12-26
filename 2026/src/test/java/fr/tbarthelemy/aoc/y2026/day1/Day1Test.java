package fr.tbarthelemy.aoc.y2026.day1;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import org.junit.jupiter.api.Test;

import static fr.tbarthelemy.aoc.y2026.day1.Day1.solvePart1;
import static fr.tbarthelemy.aoc.y2026.day1.Day1.solvePart2;
import static org.junit.jupiter.api.Assertions.*;

class Day1Test {

    @Test
    void main() {
        //Given
        String[] ids = ReadInput.read(1, true);

        //When
        int gizmosContraptionsApparatuses = solvePart1(ids);

        //Then
        assertEquals(186276, gizmosContraptionsApparatuses);

        //When
        int thingamabobsThingamajigsScrews = solvePart2(ids);

        //Then
        assertEquals(193050, thingamabobsThingamajigsScrews);
    }

}