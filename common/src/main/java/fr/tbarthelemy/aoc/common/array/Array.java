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

    public static char[] createCopy(char[] array) {
        char[] copyArray = new char[array.length];
        System.arraycopy(array, 0, copyArray, 0, array.length);
        return copyArray;
    }

    public static boolean contains(char[] array, char value) {
        for (int k = 0;k < array.length; k++) {
            if (array[k] == value) {
                return true;
            }
        }
        return false;
    }

    public static boolean contains(int[] array, int value) {
        for (int k = 0;k < array.length; k++) {
            if (array[k] == value) {
                return true;
            }
        }
        return false;
    }

    public static int count(String[] array, String value) {
        int nbOccurrences = 0;
        for (int k = 0;k < array.length; k++) {
            if (array[k].equals(value)) {
                nbOccurrences++;
            }
        }
        return nbOccurrences;
    }

    public static int count(char[] array, char value) {
        int nbOccurrences = 0;
        for (int k = 0;k < array.length; k++) {
            if (array[k] == value) {
                nbOccurrences++;
            }
        }
        return nbOccurrences;
    }

    public static int count(boolean[] array, boolean value) {
        int nbOccurrences = 0;
        for (int k = 0;k < array.length; k++) {
            if (array[k] == value) {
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
