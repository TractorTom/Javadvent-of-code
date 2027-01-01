package fr.tbarthelemy.aoc.y2026.day9;

import fr.tbarthelemy.aoc.common.matrix.Matrix;
import fr.tbarthelemy.aoc.common.reading.ReadInput;

public class Day9 {

    static void main() {
        String[] mainboard = ReadInput.read(9);
        System.out.println(solvePart1(mainboard));
        System.out.println(solvePart2(mainboard));
    }

    static long solvePart1(String[] mainboard) {
        Matrix<Character> matrix = Matrix.fromStrings(mainboard);
        matrix.addOutline('#');
        IceCreamParlor parlor = new IceCreamParlor(matrix);
        parlor.completeSingleShape(false);
        return parlor.countTime();
    }

    static long solvePart2(String[] mainboard) {
        Matrix<Character> matrix = Matrix.fromStrings(mainboard);
        matrix.addOutline('#');
        IceCreamParlor parlor = new IceCreamParlor(matrix);
        parlor.completeSingleShape(true);
        return parlor.countTime();
    }

}
