package fr.tbarthelemy.aoc.common.array;

import java.util.Arrays;

public class Array {

    public static int[] repeat(int value, int nbRepetitions) {
        int[] intArray  = new int[nbRepetitions];
        Arrays.fill(intArray, value);
        return intArray;
    }
    public static long[] repeat(long value, int nbRepetitions) {
        long[] longArray  = new long[nbRepetitions];
        Arrays.fill(longArray, value);
        return longArray;
    }
    public static char[] repeat(char value, int nbRepetitions) {
        char[] charArray  = new char[nbRepetitions];
        Arrays.fill(charArray, value);
        return charArray;
    }
    public static boolean[] repeat(boolean value, int nbRepetitions) {
        boolean[] booleanArray  = new boolean[nbRepetitions];
        Arrays.fill(booleanArray, value);
        return booleanArray;
    }

    public static int[][] repeat(int value, int nrow, int ncol) {
        int[][] grid = new int[nrow][ncol];
        for (int k = 0; k < nrow; k++) {
            grid[k] = repeat(value, ncol);
        }
        return grid;
    }

    public static long[][] repeat(long value, int nrow, int ncol) {
        long[][] grid = new long[nrow][ncol];
        for (int k = 0; k < nrow; k++) {
            grid[k] = repeat(value, ncol);
        }
        return grid;
    }

    public static boolean[][] repeat(boolean value, int nrow, int ncol) {
        boolean[][] grid = new boolean[nrow][ncol];
        for (int k = 0; k < nrow; k++) {
            grid[k] = repeat(value, ncol);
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

    public static char[] createCopy(char[] array) {
        char[] copyArray = new char[array.length];
        System.arraycopy(array, 0, copyArray, 0, array.length);
        return copyArray;
    }

    public static boolean contains(char[] array, char value) {
        for (char c : array) {
            if (c == value) {
                return true;
            }
        }
        return false;
    }

    public static boolean contains(int[] array, int value) {
        for (int i : array) {
            if (i == value) {
                return true;
            }
        }
        return false;
    }

    public static int count(String[] array, String value) {
        int nbOccurrences = 0;
        for (String s : array) {
            if (s.equals(value)) {
                nbOccurrences++;
            }
        }
        return nbOccurrences;
    }

    public static int count(char[] array, char value) {
        int nbOccurrences = 0;
        for (char c : array) {
            if (c == value) {
                nbOccurrences++;
            }
        }
        return nbOccurrences;
    }

    public static int count(boolean[] array, boolean value) {
        int nbOccurrences = 0;
        for (boolean b : array) {
            if (b == value) {
                nbOccurrences++;
            }
        }
        return nbOccurrences;
    }

    public static int[] findValue(char[] array, char value) {
        int[] indexValues = new int[count(array, value)];
        int idCount = 0;
        for (int k = 0;k < array.length; k++) {
            if (array[k] == value) {
                indexValues[idCount++] = k;
            }
        }
        return indexValues;
    }
}
