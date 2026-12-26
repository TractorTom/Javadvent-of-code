package fr.tbarthelemy.aoc.y2026.day9;

import fr.tbarthelemy.aoc.common.reading.ReadInput;
import static fr.tbarthelemy.aoc.common.matrix.Matrix.addOutline;
import static fr.tbarthelemy.aoc.common.translating.Translating.fromStringArrayToCharMatrix;

public class Day9 {

    static void main() {
        String[] mainboard = ReadInput.read(9);
        System.out.println(solvePart1(mainboard));
        System.out.println(solvePart2(mainboard));
    }

    static long solvePart1(String[] mainboard) {
        char[][] matrix = addOutline(fromStringArrayToCharMatrix(mainboard), '#');
        IceCreamParlor parlor = new IceCreamParlor(matrix);
        parlor.completeSingleShape(false);
        return parlor.countTime();
    }

    static long solvePart2(String[] mainboard) {
        char[][] matrix = addOutline(fromStringArrayToCharMatrix(mainboard), '#');
        IceCreamParlor parlor = new IceCreamParlor(matrix);
        parlor.completeSingleShape(true);
        return parlor.countTime();
    }

}
