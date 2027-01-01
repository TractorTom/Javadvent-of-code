package fr.tbarthelemy.aoc.y2026.day12;

import fr.tbarthelemy.aoc.common.reading.ReadInput;

import static fr.tbarthelemy.aoc.common.direction.Direction.LEFT;
import static fr.tbarthelemy.aoc.common.direction.Direction.RIGHT;

public class Day12 {

    static void main() {
        String[] schematic = ReadInput.read(12);
        System.out.println(solvePart1(schematic));
    }

    static long solvePart1(String[] schematic) {
        Workshop ws = new Workshop(schematic);
        ws.fillDistanceMatrix();
        return ws.distance[9].get('T').get(LEFT).get(RIGHT);
    }

}
