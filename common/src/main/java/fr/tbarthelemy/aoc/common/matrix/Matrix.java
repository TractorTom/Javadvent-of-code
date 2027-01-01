package fr.tbarthelemy.aoc.common.matrix;

import fr.tbarthelemy.aoc.common.array.Array;
import fr.tbarthelemy.aoc.common.translating.Translating;

import java.util.Arrays;
import java.util.Objects;

public class Matrix<T> {
    T[][] grid;

    public Matrix(T value, int nrow, int ncol) {
        this.grid = createEmpty(nrow, ncol);
        for (int row = 0; row < nrow; row++) {
            Arrays.fill(this.grid[row], value);
        }
    }

    public Matrix(T[][] grid) {
        this.grid = createEmpty(grid.length, grid[0].length);
        for (int row = 0; row < grid.length; row++) {
            System.arraycopy(grid[row], 0, this.grid[row], 0, grid[row].length);
        }
    }

    public Matrix(Matrix<T> grid) {
        this.grid = grid.createCopy();
    }

    public static Matrix<Character> fromStrings(String[] grid) {
        return new Matrix<>(Translating.fromStringArrayToCharacterMatrix(grid));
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

    public static boolean[][] repeat(boolean value, int nrow, int ncol) {
        boolean[][] grid = new boolean[nrow][ncol];
        for (int k = 0; k < nrow; k++) {
            grid[k] = Array.repeat(value, ncol);
        }
        return grid;
    }

    public static void display(boolean[][] grid) {
        for (boolean[] line : grid) {
            System.out.println(Arrays.toString(line));
        }
    }

    public static void display(int[][] grid) {
        for (int[] line : grid) {
            System.out.println(Arrays.toString(line));
        }
    }

    public static void display(long[][] grid) {
        for (long[] line : grid) {
            System.out.println(Arrays.toString(line));
        }
    }

    public void addOutline(T value) {
        int nrow = this.nrow();
        int ncol = this.ncol();
        T[][] matrixExpanded = createEmpty(nrow + 2, ncol + 2);
        for (int row = 0; row < nrow + 2; row++) {
            Arrays.fill(matrixExpanded[row], value);
        }
        for (int row = 0; row < nrow; row++) {
            System.arraycopy(this.grid[row], 0, matrixExpanded[row + 1], 1, ncol);
        }
        this.grid = matrixExpanded;
    }

    public T[][] createCopy() {
        T[][] copyMatrix = createEmpty(this.nrow(), this.ncol());
        for (int row = 0; row < this.nrow(); row++) {
            System.arraycopy(this.grid[row], 0, copyMatrix[row], 0, this.grid[row].length);
        }
        return copyMatrix;
    }

    public boolean contains(T value) {
        for (T[] row : this.grid) {
            for (T cell : row) {
                if (Objects.equals(cell, value)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void display() {
        for (T[] line : this.grid) {
            if (line.length > 0 && line[0] instanceof Character) {
                StringBuilder compact = new StringBuilder();
                for (T cell : line) {
                    compact.append(cell);
                }
                System.out.println(compact);
            } else {
                System.out.println(Arrays.toString(line));
            }
        }
    }

    public T getValue(Position position) {
        return this.grid[position.row()][position.col()];
    }

    public T getValue(int row, int col) {
        return this.grid[row][col];
    }

    public T getValue(int[] position) {
        return this.grid[position[0]][position[1]];
    }

    public int nrow() {
        return this.grid.length;
    }

    public int ncol() {
        return this.grid[0].length;
    }

    public void putValue(T value, Position position) {
        this.putValue(value, position.row(), position.col());
    }

    public void putValue(T value, int row, int col) {
        this.grid[row][col] = value;
    }

    private static <E> E[][] createEmpty(int nrow, int ncol) {
        @SuppressWarnings("unchecked")
        E[][] grid = (E[][]) new Object[nrow][ncol];
        return grid;
    }
}
