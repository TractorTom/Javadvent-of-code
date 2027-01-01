package fr.tbarthelemy.aoc.common.matrix;

import fr.tbarthelemy.aoc.common.array.Array;

import java.util.Arrays;

import static fr.tbarthelemy.aoc.common.translating.Translating.fromStringArrayToCharMatrix;

public class Matrix {
    char[][] grid;

    public Matrix(Matrix grid) {
        this.grid = grid.createCopy();
    }

    public Matrix(char[][] grid) {
        this.grid = grid;
    }

    public Matrix(String[] grid) {
        this.grid = fromStringArrayToCharMatrix(grid);
    }

    public void addOutline(char value) {
        int nrow = this.nrow();
        int ncol = this.ncol();
        char[][] matrixExpanded  = new char[nrow + 2][ncol + 2];
        matrixExpanded[0] = Array.repeat(value, ncol + 2);
        matrixExpanded[nrow + 1] = Array.repeat(value, ncol + 2);
        for (int row = 1;row < nrow + 1;row++) {
            matrixExpanded[row][0] = value;
            matrixExpanded[row][ncol + 1] = value;
            for (int col = 1; col < ncol + 1; col ++) {
                matrixExpanded[row][col] = this.getValue(row - 1, col - 1);
            }
        }
        this.grid = matrixExpanded;
    }

    public char[][] createCopy() {
        int nrow = this.nrow();
        int ncol = this.ncol();
        char[][] copyMatrix = new char[nrow][ncol];
        for (int row = 0;row < nrow; row++) {
            copyMatrix[row] = Array.createCopy(grid[row]);
        }
        return copyMatrix;
    }

    public static char[][] createCopy(char[][] matrix) {
        Matrix matrixObject = new Matrix(matrix);
        return matrixObject.createCopy();
    }

    public boolean contains(char value) {
        int nrow = this.nrow();
        int ncol = this.ncol();
        for (int row = 0;row < nrow; row++) {
            for (int col = 0; col < ncol; col ++) {
                if (this.getValue(row, col) == value) {
                    return true;
                }
            }
        }
        return false;
    }

    public void display() {
        for (char[] line: this.grid) {
            System.out.println(new String(line));
        }
    }

    public static void display(boolean[][] grid) {
        for (boolean[] line: grid) {
            System.out.println(Arrays.toString(line));
        }
    }

    public static void display(int[][] grid) {
        for (int[] line: grid) {
            System.out.println(Arrays.toString(line));
        }
    }

    public static void display(long[][] grid) {
        for (long[] line: grid) {
            System.out.println(Arrays.toString(line));
        }
    }

    public char getValue(Position position) {
        return this.grid[position.row][position.col];
    }

    public char getValue(int row, int col) {
        return this.grid[row][col];
    }

    public char getValue(int[] position) {
        return this.grid[position[0]][position[1]];
    }

    public int nrow() {
        return this.grid.length;
    }

    public int ncol() {
        return this.grid[0].length;
    }

    public void putValue(char value, Position position) {
        this.putValue(value, position.row, position.col);
    }

    public void putValue(char value, int row, int col) {
        this.grid[row][col] = value;
    }

    public static boolean[][] repeat(boolean value, int nrow, int ncol) {
        boolean[][] grid = new boolean[nrow][ncol];
        for (int k = 0; k < nrow; k++) {
            grid[k] = Array.repeat(value, ncol);
        }
        return grid;
    }

    public static int[][] repeat(int value, int nrow, int ncol) {
        int[][] grid = new int[nrow][ncol];
        for (int k = 0; k < nrow; k++) {
            grid[k] = Array.repeat(value, ncol);
        }
        return grid;
    }

    public static long[][] repeat(long value, int nrow, int ncol) {
        long[][] grid = new long[nrow][ncol];
        for (int k = 0; k < nrow; k++) {
            grid[k] = Array.repeat(value, ncol);
        }
        return grid;
    }
}
