package fr.tbarthelemy.aoc.common.array;

import java.util.Arrays;

public class Array {

    public static char[] repeatChar(char value, int nbRepetitions) {
        char[] charArray  = new char[nbRepetitions];
        Arrays.fill(charArray, value);
        return charArray;
    }

    public static char[] createCopy(char[] array) {
        char[] copyArray = new char[array.length];
        System.arraycopy(array, 0, copyArray, 0, array.length);
        return copyArray;
    }

    public static boolean[] createCopy(boolean[] array) {
        boolean[] copyArray = new boolean[array.length];
        System.arraycopy(array, 0, copyArray, 0, array.length);
        return copyArray;
    }

    public static int[] createCopy(int[] array) {
        int[] copyArray = new int[array.length];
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
}
