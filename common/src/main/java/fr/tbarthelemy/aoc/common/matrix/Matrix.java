package fr.tbarthelemy.aoc.common.matrix;

import fr.tbarthelemy.aoc.common.array.Array;

import static fr.tbarthelemy.aoc.common.array.Array.repeatChar;

public class Matrix {

    public static char[][] addOutline(char[][] matrix, char value) {
        int nrow = matrix.length;
        int ncol = matrix[0].length;
        char[][] matrixExpanded  = new char[nrow + 2][ncol + 2];
        matrixExpanded[0] = repeatChar(value, ncol + 2);
        matrixExpanded[nrow + 1] = repeatChar(value, ncol + 2);
        for (int row = 1;row < nrow + 1;row++) {
            matrixExpanded[row][0] = value;
            matrixExpanded[row][ncol + 1] = value;
            for (int col = 1; col < ncol + 1; col ++) {
                matrixExpanded[row][col] = matrix[row - 1][col - 1];
            }
        }
        return matrixExpanded;
    }

    public static char[][] createCopy(char[][] matrix) {
        int nrow = matrix.length;
        int ncol = matrix[0].length;
        char[][] copyMatrix = new char[nrow][ncol];
        for (int row = 0;row < nrow; row++) {
            copyMatrix[row] = Array.createCopy(matrix[row]);
        }
        return copyMatrix;
    }

    public static boolean[][] createCopy(boolean[][] matrix) {
        int nrow = matrix.length;
        int ncol = matrix[0].length;
        boolean[][] copyMatrix = new boolean[nrow][ncol];
        for (int row = 0;row < nrow;row++) {
            copyMatrix[row] = Array.createCopy(matrix[row]);
        }
        return copyMatrix;
    }

    public static boolean contains(char[][] matrix, char value) {
        int nrow = matrix.length;
        int ncol = matrix[0].length;
        for (int row = 0;row < nrow; row++) {
            for (int col = 0; col < ncol; col ++) {
                if (matrix[row][col] == value) {
                    return true;
                }
            }
        }
        return false;
    }

    void display(char[][] matrix) {
        for (char[] line: matrix) {
            System.out.println(new String(line));
        }
    }

}
