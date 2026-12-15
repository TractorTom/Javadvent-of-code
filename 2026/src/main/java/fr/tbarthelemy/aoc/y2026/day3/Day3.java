package fr.tbarthelemy.aoc.y2026.day3;

import fr.tbarthelemy.aoc.common.reading.ReadInput;

import static fr.tbarthelemy.aoc.common.translating.Translating.fromStringArrayToCharMatrix;

public class Day3 {

    static void main() {
        String[] forest = ReadInput.read(3);
        System.out.println(solvePart1(forest));
        System.out.println(solvePart2(forest));
    }

    static int solvePart1(String[] forest) {
        char[][] matrix = fromStringArrayToCharMatrix(forest);
        return countSquare(matrix);
    }

    static int solvePart2(String[] forest) {
        char[][] matrix = fromStringArrayToCharMatrix(forest);
        return countTurnedSquare(matrix);
    }

    static int countSquare(char[][] forest) {
        int nrow = forest.length;
        int ncol = forest[0].length;
        int nbSquare = 0;

        for (int row = 0; row < nrow - 1; row++) {
            for (int col = 0; col < ncol - 1; col++) {
                if (forest[row][col] == '#') {
                    nbSquare = nbSquare + countSquare(forest, row, col);
                }
            }
        }
        return nbSquare;
    }

    static int countSquare(char[][] forest, int row, int col) {
        int nrow = forest.length;
        int ncol = forest[0].length;
        int nbSquare = 0;
        for (int offset = 1; offset < Math.min(nrow - row, ncol - col); offset++) {
            if (forest[row][col + offset] == '#' && forest[row + offset][col + offset] == '#' && forest[row + offset][col] == '#') {
                nbSquare = nbSquare + 1;
            }
        }
        return nbSquare;
    }

    static char[] createContour(char[][] forest, int row, int col, int offset) {
        char[] contour = new char[4 * offset];
        int id = 0;
        for (int k = 0;k < offset;k++) {
            contour[id] = forest[row][col + k];
            id++;
        }
        for (int k = 0;k < offset;k++) {
            contour[id] = forest[row + k][col + offset];
            id++;
        }
        for (int k = 0;k < offset;k++) {
            contour[id] = forest[row + offset][col + offset - k];
            id++;
        }
        for (int k = 0;k < offset;k++) {
            contour[id] = forest[row + offset - k][col];
            id++;
        }
        return contour;
    }

    static int countTurnedSquare(char[][] forest) {
        int nrow = forest.length;
        int ncol = forest[0].length;
        int nbSquare = 0;
        char[] contour;

        for (int row = 0; row < nrow - 1; row++) {
            for (int col = 0; col < ncol - 1; col++) {
                for (int offset = 1; offset < Math.min(nrow - row, ncol - col); offset++) {
                    contour = createContour(forest, row, col, offset);
                    nbSquare = nbSquare + countTurnedSquare(contour);
                }
            }
        }
        return nbSquare;
    }

    static int countTurnedSquare(char[] contour) {
        int offset = contour.length / 4;
        int nbSquare = 0;
        for (int k = 0; k < offset; k++) {
            if (contour[k] == '#' && contour[k + offset] == '#' && contour[k + 2 * offset] == '#' && contour[k + 3 * offset] == '#') {
                nbSquare = nbSquare + 1;
            }
        }
        return nbSquare;
    }
}
