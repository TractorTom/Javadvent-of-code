package fr.tbarthelemy.aoc.common.translating;

public class Translating {

    public static Character[] fromCharArrayToCharacterArray(char[] array) {
        Character[] newArray = new Character[array.length];
        for (int k = 0; k < array.length; k++) {
            newArray[k] = array[k];
        }
        return newArray;
    }

    public static char[][] fromStringArrayToCharMatrix(String[] array) {
        int nrow = array.length;
        int ncol = array[0].length();
        char[][] matrix = new char[nrow][ncol];
        for (int k = 0;k < nrow;k++) {
            matrix[k] = array[k].toCharArray();
        }
        return(matrix);
    }
}
